package com.inttegro;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.inttegro.apps.*;
import com.inttegro.balances.*;
import com.inttegro.diagnostics.ErrorReport;
import com.inttegro.diagnostics.ErrorReportingPolicy;
import com.inttegro.messages.*;
import com.inttegro.money.AmountParams;
import com.inttegro.money.Currency;
import com.inttegro.orders.*;
import com.inttegro.paymentmethods.MobileMoneyNetwork;
import com.inttegro.prices.PriceParams;
import com.inttegro.products.*;
import com.inttegro.purchaseintents.*;
import com.inttegro.refunds.*;
import com.inttegro.search.ResourceSearchPage;
import com.inttegro.search.ResourceSearchRequest;
import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.api.trace.propagation.W3CTraceContextPropagator;
import io.opentelemetry.context.propagation.ContextPropagators;
import io.opentelemetry.sdk.OpenTelemetrySdk;
import io.opentelemetry.sdk.common.CompletableResultCode;
import io.opentelemetry.sdk.trace.SdkTracerProvider;
import io.opentelemetry.sdk.trace.data.SpanData;
import io.opentelemetry.sdk.trace.export.SimpleSpanProcessor;
import io.opentelemetry.sdk.trace.export.SpanExporter;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {
    private static final Pattern UUID_V7_PATTERN = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-7[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}", Pattern.CASE_INSENSITIVE);

    private HttpServer server;
    private String baseUrl;

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress(0), 0);
        server.setExecutor(Executors.newSingleThreadExecutor());
        baseUrl = "http://localhost:" + server.getAddress().getPort();
    }

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    void requestSuccessParsesBody() throws Exception {
        server.createContext("/ping", new JsonHandler(200, "{\"ok\":true}"));
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        var resp = client.request("GET", "/ping", null, OkResponse.class);
        assertTrue(resp.ok);
    }

    @Test
    void responseEnvelopeExposesResponseOnlyMetadata() throws Exception {
        server.createContext("/orders/create", exchange -> {
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("x-request-id", "req_123");
            exchange.getResponseHeaders().set("Retry-After", "15");
            byte[] response = ("{\"order\":{\"id\":\"or_123\"},"
                    + "\"response_meta\":{\"request_id\":\"req_123\","
                    + "\"debug\":{\"provider_attempts\":1}}}")
                    .getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(response);
            }
        });
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        ApiResponse<Order> response = client.orders().createWithResponse(
                OrderCreateParams.builder()
                        .customerId("cu_123")
                        .lineItem(OrderLineItemParams.builder().type(LineItemType.PRODUCT).build())
                        .build()
        );

        assertEquals("or_123", response.getData().id);
        assertEquals(200, response.getStatusCode());
        assertEquals("req_123", response.getRequestId());
        assertEquals("15", response.getRetryAfter());
        assertEquals("req_123", response.getMeta().get("request_id"));
    }

    @Test
    void requestMetadataSerializesTypedResponseProjection() throws Exception {
        RequestMeta meta = RequestMeta.builder()
                .response(RequestResponse.builder()
                        .select("order", PropertySelection.pick("id", "status", "customer.name"))
                        .select("payment", PropertySelection.omit("latest_error"))
                        .build())
                .build();

        assertEquals(
                "{\"response\":{\"projection\":{\"order\":{\"pick\":[\"id\",\"status\",\"customer.name\"]},\"payment\":{\"omit\":[\"latest_error\"]}}}}",
                mapper().writeValueAsString(meta)
        );
    }

    @Test
    void resourceSearchIsTypedAndAvailableOnEverySupportedResource() throws Exception {
        List<String> requestBodies = new ArrayList<>();
        String response = """
                {"search":{
                  "resource_types":["product"],
                  "sort":{"field":"relevance","direction":"desc"},
                  "page_size":10,
                  "result_count":1,
                  "has_more":false,
                  "total":{"value":1,"relation":"exact"},
                  "resource_totals":[{"resource_type":"product","value":1,"relation":"exact"}],
                  "results":[{
                    "resource":{"type":"product","id":"prod_123"},
                    "title":"Tea guide",
                    "amount":{"currency":"ghs","value":5000},
                    "updated_at":"2026-09-21T12:00:00Z"
                  }],
                  "facets":[],
                  "next_cursor":null,
                  "freshness":{"state":"current","observed_at":"2026-09-21T12:00:01Z","resources":[]}
                }}
                """;
        for (String path : List.of(
                "/customers/search",
                "/financial_accounts/search",
                "/orders/search",
                "/payouts/search",
                "/products/search"
        )) {
            JsonHandler handler = new JsonHandler(200, response);
            server.createContext(path, exchange -> {
                requestBodies.add(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
                handler.handle(exchange);
            });
        }
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        ResourceSearchRequest request = ResourceSearchRequest.builder()
                .text("tea")
                .sort(ResourceSearchRequest.Sort.of(
                        ResourceSearchRequest.SortField.RELEVANCE,
                        ResourceSearchRequest.SortDirection.DESC
                ))
                .pageSize(10)
                .build();

        List<ResourceSearchPage> pages = List.of(
                client.customers().search(request),
                client.financialAccounts().search(request),
                client.orders().search(request),
                client.payouts().search(request),
                client.products().search(request)
        );

        assertEquals(5, pages.size());
        assertTrue(requestBodies.stream().noneMatch(body -> body.contains("request_meta")));
        assertEquals("prod_123", pages.get(4).results.get(0).resource.id);
        assertEquals(5000L, pages.get(4).results.get(0).amount.value);
        assertEquals(ResourceSearchPage.FreshnessState.CURRENT, pages.get(4).freshness.state);
    }

    @Test
    void requestReturnsApiError() throws Exception {
        server.createContext(
                "/ping",
                new JsonHandler(
                        400,
                        "{\"type\":\"invalid_request_parameter\",\"code\":\"invalid_payment_method\",\"url\":\"https://studio.inttegro.com/e/invalid_payment_method\",\"message\":\"missing\",\"detail\":\"Payment method not supported.\",\"fix_code\":\"change_request_parameters\",\"cause\":\"validation_failure\"}"
                )
        );
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        ApiException ex = assertThrows(ApiException.class, () -> client.request("GET", "/ping", null, OkResponse.class));
        assertEquals(400, ex.getStatusCode());
        assertEquals("invalid_payment_method", ex.getCode());
        assertTrue(ex.getMessage().contains("missing"));
    }

    @Test
    void telemetryTracesLogicalOperationPropagatesAndRedactsRequestData() throws Exception {
        AtomicReference<String> traceparent = new AtomicReference<>();
        server.createContext("/orders/lookup", exchange -> {
            traceparent.set(exchange.getRequestHeaders().getFirst("traceparent"));
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("x-request-id", "req_telemetry");
            byte[] response = "{\"order\":{\"id\":\"or_private_123\"}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(response);
            }
        });
        server.start();

        RecordingSpanExporter exporter = new RecordingSpanExporter();
        try (SdkTracerProvider provider = SdkTracerProvider.builder()
                .addSpanProcessor(SimpleSpanProcessor.create(exporter))
                .build()) {
            OpenTelemetrySdk openTelemetry = OpenTelemetrySdk.builder()
                    .setTracerProvider(provider)
                    .setPropagators(ContextPropagators.create(W3CTraceContextPropagator.getInstance()))
                    .build();
            Client client = new Client("sk_test_do_not_trace", baseUrl, null, openTelemetry);
            client.request(
                    "POST",
                    "/orders/lookup",
                    Map.of("order_id", "or_private_123"),
                    Map.class
            );
        }

        assertNotNull(traceparent.get());
        assertFalse(traceparent.get().isBlank());
        assertEquals(1, exporter.spans.size());
        SpanData span = exporter.spans.get(0);
        assertEquals("inttegro.orders.lookup", span.getName());
        assertEquals("orders.lookup", span.getAttributes().get(AttributeKey.stringKey("inttegro.operation.name")));
        assertEquals(200L, span.getAttributes().get(AttributeKey.longKey("http.response.status_code")));
        assertEquals("req_telemetry", span.getAttributes().get(AttributeKey.stringKey("inttegro.request.id")));
        assertTrue(span.getEvents().stream().anyMatch(event -> event.getName().equals("inttegro.request.prepared")));
        assertTrue(span.getEvents().stream().anyMatch(event -> event.getName().equals("inttegro.http.attempt.started")));
        assertTrue(span.getEvents().stream().anyMatch(event -> event.getName().equals("inttegro.response.received")));
        assertTrue(span.getEvents().stream().anyMatch(event -> event.getName().equals("inttegro.response.decoded")));

        String telemetryText = span.getAttributes().toString() + span.getEvents();
        assertFalse(telemetryText.contains("sk_test_do_not_trace"));
        assertFalse(telemetryText.contains("or_private_123"));
    }

    @Test
    void telemetryDoesNotNameUnknownRoutesFromResourceIds() {
        RecordingSpanExporter exporter = new RecordingSpanExporter();
        try (SdkTracerProvider provider = SdkTracerProvider.builder()
                .addSpanProcessor(SimpleSpanProcessor.create(exporter))
                .build()) {
            OpenTelemetrySdk openTelemetry = OpenTelemetrySdk.builder().setTracerProvider(provider).build();
            Telemetry telemetry = new Telemetry(openTelemetry, "https://api.inttegro.com", true);
            try (Telemetry.Request ignored = telemetry.start("GET", "/orders/or_private_123", null)) {
                // Closing the request completes the span.
            }
        }

        SpanData span = exporter.spans.get(0);
        assertEquals("inttegro.http.request", span.getName());
        assertNull(span.getAttributes().get(AttributeKey.stringKey("url.template")));
        assertFalse(span.getAttributes().toString().contains("or_private_123"));
    }

    @Test
    void telemetryRecordsSafeHttpFailure() throws Exception {
        server.createContext("/orders/lookup", new JsonHandler(401, "{\"message\":\"sk_live_private must never be traced\"}"));
        server.start();

        RecordingSpanExporter exporter = new RecordingSpanExporter();
        try (SdkTracerProvider provider = SdkTracerProvider.builder()
                .addSpanProcessor(SimpleSpanProcessor.create(exporter))
                .build()) {
            OpenTelemetrySdk openTelemetry = OpenTelemetrySdk.builder().setTracerProvider(provider).build();
            Client client = new Client("sk_live_private", baseUrl, null, openTelemetry);
            assertThrows(ApiException.class, () -> client.request(
                    "POST",
                    "/orders/lookup",
                    Map.of("order_id", "or_private"),
                    Map.class
            ));
        }

        SpanData span = exporter.spans.get(0);
        assertEquals(StatusCode.ERROR, span.getStatus().getStatusCode());
        assertEquals("http_401", span.getAttributes().get(AttributeKey.stringKey("error.type")));
        assertTrue(span.getEvents().stream().anyMatch(event -> event.getName().equals("inttegro.request.failed")));
        String telemetryText = span.getAttributes().toString() + span.getEvents();
        assertFalse(telemetryText.contains("sk_live_private"));
        assertFalse(telemetryText.contains("or_private"));
    }

    @Test
    void reportsOnePrivacySafeFinalFailureWhenConfigured() throws Exception {
        server.createContext("/orders/lookup", exchange -> {
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("x-request-id", "req_456");
            byte[] response = ("{\"error\":{\"type\":\"transient_error\","
                    + "\"code\":\"provider_failed\",\"fix_code\":\"repeat_same_request\","
                    + "\"message\":\"private provider detail\"}}")
                    .getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(503, response.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(response);
            }
        });
        server.start();

        List<ErrorReport> reports = new ArrayList<>();
        Client client = new Client(
                "sk_live_must_not_appear",
                baseUrl,
                null,
                OpenTelemetry.noop(),
                false,
                report -> {
                    reports.add(report);
                    throw new IllegalStateException("collector unavailable");
                },
                ErrorReportingPolicy.UNEXPECTED
        );
        ApiException exception = assertThrows(ApiException.class, () -> client.request(
                "POST",
                "/orders/lookup",
                Map.of("order_id", "or_private"),
                Map.class
        ));

        assertEquals(1, reports.size());
        ErrorReport report = reports.get(0);
        assertEquals("http_503", report.category());
        assertEquals("orders.lookup", report.operation());
        assertEquals("POST", report.http().method());
        assertEquals("/orders/lookup", report.http().route());
        assertEquals(503, report.http().statusCode());
        assertEquals("req_456", report.http().requestId());
        assertEquals("transient_error", report.apiError().type());
        assertEquals("inttegro:java:orders.lookup:http_503:503", report.fingerprint());
        assertSame(report, exception.getReport());
        String encoded = mapper().writeValueAsString(report);
        assertFalse(encoded.contains("private provider detail"));
        assertFalse(encoded.contains("sk_live_must_not_appear"));
        assertFalse(encoded.contains("or_private"));
    }

    @Test
    void defaultErrorReportingSkipsExpectedApiErrors() throws Exception {
        server.createContext("/orders/lookup", new JsonHandler(400, "{\"error\":{\"type\":\"invalid_request_parameter\"}}"));
        server.start();

        List<ErrorReport> reports = new ArrayList<>();
        Client client = new Client(
                "test",
                baseUrl,
                null,
                OpenTelemetry.noop(),
                false,
                reports::add,
                ErrorReportingPolicy.UNEXPECTED
        );
        ApiException exception = assertThrows(ApiException.class, () -> client.request(
                "POST",
                "/orders/lookup",
                null,
                Map.class
        ));

        assertTrue(reports.isEmpty());
        assertNull(exception.getReport());
    }

    @Test
    void balancesReturnsSnapshot() throws Exception {
        server.createContext("/balances", new JsonHandler(200, "{\"balances\":{\"ghs\":{\"available\":{\"amount\":1000},\"pending\":{\"amount\":200},\"reserved\":{\"amount\":100},\"refund\":{\"amount\":50},\"includes_transactions_before\":\"2026-09-09T12:00:00Z\"}}}"));
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        var resp = client.balances().get();
        assertEquals(1000L, resp.ghs.available.amount);
    }

    @Test
    void purchaseIntentExposesNestedResponseTypes() throws Exception {
        String json = "{" +
                "\"allow_variants\":false,\"created_at\":\"2026-09-09T12:00:00Z\",\"id\":\"sale_123\"," +
                "\"merchant\":{\"organization_name\":\"Tea House Ltd\"}," +
                "\"presentation\":{\"buy_page\":{\"text\":{\"checkout_section_title\":\"Support this cause\"}}}," +
                "\"product\":{\"active\":true,\"created_at\":\"2026-09-09T11:00:00Z\",\"dimensions\":{\"digital\":{\"bytes\":1024}},\"id\":\"prod_123\",\"name\":\"Tea guide\",\"type\":\"digital\"}," +
                "\"quantity\":{\"min\":1},\"status\":\"active\"," +
                "\"usage\":{\"order\":{\"created_at\":\"2026-09-09T12:02:00Z\",\"id\":\"or_123\"},\"single_use\":true}}";

        PurchaseIntent intent = mapper().readValue(json, PurchaseIntent.class);

        assertEquals("Tea House Ltd", intent.merchant.organizationName);
        assertEquals(1024.0, intent.product.dimensions.digital.bytes);
        assertEquals("or_123", intent.usage.order.id);
        assertEquals(PurchaseIntentStatus.ACTIVE, intent.status);
        assertEquals("Support this cause", intent.presentation.buyPage.text.checkoutSectionTitle);

        CreatePurchaseIntentParams create = CreatePurchaseIntentParams.builder()
                .quantity(new PurchaseIntentQuantity())
                .presentation(PurchaseIntentPresentation.builder()
                        .buyPage(PurchaseIntentBuyPagePresentation.builder()
                                .text(PurchaseIntentBuyPageText.builder()
                                        .amountFieldLabel("Your contribution")
                                        .build())
                                .build())
                        .build())
                .build();
        assertTrue(mapper().writeValueAsString(create).contains("\"amount_field_label\":\"Your contribution\""));
    }

    @Test
    void purchaseIntentUpdateMapPreservesExplicitTextReset() throws Exception {
        AtomicReference<String> requestBody = new AtomicReference<>();
        String response = "{\"purchase_intent\":{" +
                "\"allow_variants\":false,\"created_at\":\"2026-09-09T12:00:00Z\",\"id\":\"sale_123\"," +
                "\"quantity\":{\"min\":1},\"status\":\"active\",\"usage\":{\"multi_use\":true}}}";
        server.createContext("/purchase_intents/update", exchange ->
                captureJson(exchange, requestBody, response));
        server.start();

        Map<String, Object> text = new HashMap<>();
        text.put("checkout_section_title", "Contribute now");
        text.put("amount_field_label", null);
        Map<String, Object> payload = new HashMap<>();
        payload.put("id", "sale_123");
        payload.put("presentation", Map.of("buy_page", Map.of("text", text)));

        Client client = new Client("sk_test_123", baseUrl, null);
        client.purchaseIntents().update(payload);

        JsonNode sent = mapper().readTree(requestBody.get());
        JsonNode sentText = sent.path("presentation").path("buy_page").path("text");
        assertEquals("Contribute now", sentText.path("checkout_section_title").asText());
        assertTrue(sentText.has("amount_field_label"));
        assertTrue(sentText.get("amount_field_label").isNull());
        assertFalse(sentText.has("primary_action_label"));
    }

    @Test
    void balanceTransactionsDeserializeSemanticSourcesAndOrderEmbedding() throws Exception {
        ObjectMapper mapper = mapper();
        BalanceTransaction payment = mapper.readValue(
		"{\"id\":\"bt_payment\",\"type\":\"payment\",\"payment_id\":\"py_123\",\"order_id\":\"or_123\",\"amount\":{\"currency\":\"ghs\",\"value\":2500,\"available\":1500,\"pending\":1000,\"spent\":0},\"available_amount\":{\"currency\":\"ghs\",\"value\":1500},\"pending_amount\":{\"currency\":\"ghs\",\"value\":1000},\"spent_amount\":{\"currency\":\"ghs\",\"value\":0},\"allocations\":[{\"id\":\"bta_123\",\"type\":\"payout\",\"status\":\"pending\",\"payout\":{\"id\":\"po_123\",\"amount\":{\"currency\":\"ghs\",\"value\":1000}},\"created_at\":\"2026-08-31T12:01:00Z\",\"updated_at\":\"2026-08-31T12:01:00Z\"}],\"created_at\":\"2026-08-31T12:00:00Z\"}",
                BalanceTransaction.class
        );
        assertEquals(BalanceTransactionType.PAYMENT, payment.type);
        assertEquals("py_123", payment.sourceId());
        assertNull(payment.refundId);
        assertEquals(2500L, payment.amount.value);
	assertEquals(1500L, payment.amount.available);
	assertEquals(0L, payment.amount.spent);
	assertEquals(1500L, payment.availableAmount.value);
	assertEquals(BalanceTransactionAllocationType.PAYOUT, payment.allocations.get(0).type);
	assertEquals(BalanceTransactionAllocationStatus.PENDING, payment.allocations.get(0).status);
	assertEquals("po_123", payment.allocations.get(0).payout.id);

        BalanceTransaction refund = mapper.readValue(
                "{\"id\":\"bt_refund\",\"type\":\"refund\",\"refund_id\":\"rf_123\",\"order_id\":\"or_123\",\"amount\":{\"currency\":\"ghs\",\"value\":500},\"created_at\":\"2026-08-31T12:01:00Z\"}",
                BalanceTransaction.class
        );
        assertEquals(BalanceTransactionType.REFUND, refund.type);
        assertEquals("rf_123", refund.sourceId());
        assertNull(refund.paymentId);

        Order order = mapper.readValue(
                "{\"id\":\"or_123\",\"payment\":{\"id\":\"py_123\",\"balance_transaction\":{\"id\":\"bt_payment\",\"type\":\"payment\",\"payment_id\":\"py_123\",\"order_id\":\"or_123\",\"amount\":{\"currency\":\"ghs\",\"value\":2500},\"created_at\":\"2026-08-31T12:00:00Z\"}}}",
                Order.class
        );
        assertEquals(BalanceTransactionType.PAYMENT, order.payment.balanceTransaction.type);
    }

    @Test
    void balanceTransactionPageSendsRequiredPaginationKeys() throws Exception {
        List<JsonNode> requestBodies = new ArrayList<>();
        server.createContext("/balance_transactions/page", exchange -> {
            requestBodies.add(mapper().readTree(exchange.getRequestBody()));
            new JsonHandler(200, "{\"page\":{\"number\":1,\"size\":0,\"transactions\":[]}}")
                    .handle(exchange);
        });
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        client.balanceTransactions().page(null);
        client.balanceTransactions().page(BalanceTransactionPageParams.builder().pageSize(256).build());
        client.balanceTransactions().page(BalanceTransactionPageParams.builder().pageNumber(0).build());
        client.balanceTransactions().page(
                BalanceTransactionPageParams.builder().pageNumber(7).pageSize(64).build()
        );

        assertEquals(mapper().readTree("{\"page_number\":1,\"page_size\":20}"), requestBodies.get(0));
        assertEquals(mapper().readTree("{\"page_number\":1,\"page_size\":256}"), requestBodies.get(1));
        assertEquals(mapper().readTree("{\"page_number\":0,\"page_size\":20}"), requestBodies.get(2));
        assertEquals(mapper().readTree("{\"page_number\":7,\"page_size\":64}"), requestBodies.get(3));
    }

    @Test
    void createCatalogPriceSerializesNestedAmount() throws Exception {
        ObjectMapper mapper = mapper();
        var params = com.inttegro.prices.CatalogPriceParams.builder()
                .productId("prod_123")
                .type(com.inttegro.prices.PriceType.FIXED_AMOUNT)
                .fixedAmount(AmountParams.of(Currency.GHS, 2500))
                .build();

        var body = mapper.valueToTree(params);
        assertEquals("fixed_amount", body.get("type").asText());
        assertEquals("ghs", body.get("fixed_amount").get("currency").asText());
        assertEquals(2500L, body.get("fixed_amount").get("value").asLong());
        assertFalse(body.has("amount"));
        var productPrice = com.inttegro.products.AddProductPriceParams.builder()
                .productId("prod_123")
                .type(com.inttegro.prices.PriceType.FIXED_AMOUNT)
                .fixedAmount(AmountParams.of(Currency.GHS, 2500))
                .build();
        var productPriceBody = mapper.valueToTree(productPrice);
        assertEquals("fixed_amount", productPriceBody.get("type").asText());
        assertFalse(productPriceBody.has("amount"));
        assertFalse(body.has("currency"));
        assertEquals(
                "{\"currency\":\"ghs\",\"value\":3005}",
                mapper.writeValueAsString(PriceParams.of(Currency.GHS, 3005))
        );
        var catalogPrice = mapper.readValue(
                "{\"id\":\"pr_123\",\"active\":true,\"type\":\"fixed_amount\",\"fixed_amount\":{\"currency\":\"ghs\",\"value\":3005},\"product_id\":\"prod_123\",\"created_at\":\"2026-09-02T12:00:00Z\"}",
                com.inttegro.prices.CatalogPrice.class
        );
        assertEquals("prod_123", catalogPrice.productId);
        assertEquals(3005L, catalogPrice.fixedAmount.value);
        assertEquals(OffsetDateTime.parse("2026-09-02T12:00:00Z"), catalogPrice.createdAt);
        UpdatePurchaseIntentParams updateIntent = new UpdatePurchaseIntentParams();
        updateIntent.expiresAt = OffsetDateTime.parse("2026-10-01T12:00:00Z");
        assertTrue(mapper.writeValueAsString(updateIntent).contains("\"expires_at\":\"2026-10-01T12:00:00Z\""));
        assertEquals("\"mtn\"", mapper.writeValueAsString(MobileMoneyNetwork.MTN));

        var selectedDefinition = com.inttegro.prices.CustomerSelectedAmountParams.builder()
                .currency(Currency.GHS)
                .minimum(500)
                .suggestedAmounts(List.of(
                        com.inttegro.prices.SuggestedAmountParams.builder()
                                .id("supporter")
                                .value(1000)
                                .recommended(true)
                                .build()
                ))
                .build();
        var selectedParams = com.inttegro.prices.CatalogPriceParams.builder()
                .productId("prod_donation")
                .type(com.inttegro.prices.PriceType.CUSTOMER_SELECTED_AMOUNT)
                .customerSelectedAmount(selectedDefinition)
                .build();
        var selectedBody = mapper.valueToTree(selectedParams);
        assertEquals("customer_selected_amount", selectedBody.get("type").asText());
        assertEquals(1000L, selectedBody.get("customer_selected_amount").get("suggested_amounts").get(0).get("value").asLong());
        assertFalse(selectedBody.has("amount"));

        var selectedProduct = ProductLineItemParams.builder()
                .productId("prod_donation")
                .quantity(1)
                .customerSelectedPrice(CustomerSelectedPriceInput.builder()
                        .priceId("pr_donation")
                        .selectedAmount(AmountParams.of(Currency.GHS, 750))
                        .build())
                .build();
        var selectedProductBody = mapper.valueToTree(selectedProduct);
        assertEquals("pr_donation", selectedProductBody.get("customer_selected_price").get("price_id").asText());
        assertThrows(IllegalArgumentException.class, () -> ProductLineItemParams.builder()
                .quantity(1)
                .customerSelectedPrice(CustomerSelectedPriceInput.builder()
                        .priceId("pr_donation")
                        .selectedAmount(AmountParams.of(Currency.GHS, 750))
                        .build())
                .build());
    }

    @Test
    void payoutsCancelHitsEndpoint() throws Exception {
        server.createContext("/payouts/cancel", new JsonHandler(200, "{\"payout\":{\"id\":\"po_123\",\"status\":\"canceled\"}}"));
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        var resp = client.payouts().cancel("po_123");
        assertEquals("po_123", resp.id);
        assertEquals(com.inttegro.payouts.PayoutStatus.CANCELED, resp.status);
    }

    @Test
    void payoutsDecodeCanonicalTypedFields() throws Exception {
        ObjectMapper mapper = mapper();
        var payout = mapper.readValue(
                "{\"id\":\"po_123\",\"destination_id\":\"fa_ghs\",\"execute_after\":\"2026-09-14T09:00:00Z\",\"initiated_at\":\"2026-09-14T08:55:00Z\",\"max_amount\":{\"currency\":\"ghs\",\"value\":12500},\"status\":\"failed\",\"balance_transactions\":[{\"id\":\"bt_123\",\"amount\":{\"currency\":\"ghs\",\"value\":20000},\"allocated_amount\":{\"currency\":\"ghs\",\"value\":12500},\"status\":\"reserved\"}],\"custom_data\":{\"batch\":\"weekly\"},\"error\":{\"cause\":\"temporarily_unavailable\",\"message\":\"Payout processing was temporarily unavailable.\",\"occurred_at\":\"2026-09-14T09:05:00Z\",\"type\":\"temporarily_unavailable\"},\"failed_at\":\"2026-09-14T09:05:00Z\",\"failure\":{\"detail\":\"Payout processing was temporarily unavailable.\",\"reason\":\"temporarily_unavailable\",\"retryable\":true}}",
                com.inttegro.payouts.Payout.class
        );
        assertEquals("bt_123", payout.balanceTransactions.get(0).id);
        assertEquals(Long.valueOf(20000), payout.balanceTransactions.get(0).amount.value);
        assertEquals(Long.valueOf(12500), payout.balanceTransactions.get(0).allocatedAmount.value);
        assertEquals(com.inttegro.payouts.PayoutBalanceTransactionStatus.RESERVED, payout.balanceTransactions.get(0).status);
        assertEquals("weekly", payout.customData.get("batch"));
        assertEquals("temporarily_unavailable", payout.error.type);
        assertEquals(OffsetDateTime.parse("2026-09-14T09:05:00Z"), payout.failedAt);
        assertEquals(com.inttegro.payouts.PayoutStatus.FAILED, payout.status);
        assertEquals(com.inttegro.payouts.PayoutFailureReason.TEMPORARILY_UNAVAILABLE, payout.failure.reason);
        assertTrue(payout.failure.retryable);

        var settings = mapper.readValue(
                "{\"destinations\":{\"ghs\":\"fa_ghs\"},\"limits\":{\"amount\":{\"ghs\":{\"min\":{\"value\":25000},\"max\":{\"value\":9999999}}}},\"schedule\":{\"aging_spec\":{\"abide\":\"strict\",\"public_id\":\"bt_aging_spec_168_hourly\",\"label\":\"Seven days\",\"t_plus\":\"168h\"},\"description\":\"Weekly payouts\",\"interval\":\"weekly\",\"name\":\"Weekly\",\"schedule_on\":\"monday\",\"type\":\"automatic\"}}",
                com.inttegro.payouts.PayoutSettingsLookup.class
        );
        assertEquals("fa_ghs", settings.destinations.ghs);
        assertEquals("bt_aging_spec_168_hourly", settings.schedule.agingSpec.publicId);
        assertEquals(25000L, settings.limits.amount.ghs.min.value);
        assertEquals(9999999L, settings.limits.amount.ghs.max.value);
        assertEquals("168h", settings.schedule.agingSpec.tPlus);
        assertEquals("{\"ghs\":\"fa_ghs\"}", mapper.writeValueAsString(com.inttegro.payouts.PayoutDestinations.ghs("fa_ghs")));
        assertEquals("{\"limits\":{\"amount\":{\"ghs\":{\"min\":25000,\"max\":500000}}}}", mapper.writeValueAsString(new com.inttegro.payouts.SetPayoutLimitsRequest(new com.inttegro.payouts.PayoutLimitsInput(new com.inttegro.payouts.PayoutAmountLimitsInput(new com.inttegro.payouts.PayoutAmountRangeInput(25000, 500000))))));
        assertEquals("{\"bt_aging_spec\":{\"id\":\"bt_aging_spec_48_hourly\"}}", mapper.writeValueAsString(new com.inttegro.payouts.SetPayoutBTAgingSpecRequest(new com.inttegro.payouts.PayoutBTAgingSpecSelection(com.inttegro.payouts.PayoutBTAgingSpecId.HOURLY_48))));
    }

    @Test
    void policyAgingSpecsExposeId() throws Exception {
        ObjectMapper mapper = mapper();
        var children = mapper.readValue(
                "{\"id\":\"bt_aging_spec_immediate\",\"t_plus\":\"0h\"}",
                com.inttegro.childrenpolicies.ChildrenPolicyCapabilities.BTAgingSpec.class
        );
        var operating = mapper.readValue(
                "{\"id\":\"bt_aging_spec_168_hourly\",\"t_plus\":\"168h\"}",
                com.inttegro.operatingpolicies.OperatingPolicyCapabilities.BTAgingSpec.class
        );

        assertEquals("bt_aging_spec_immediate", children.id());
        assertEquals("bt_aging_spec_168_hourly", operating.id());
    }

    @Test
    void refundsSupportCanonicalLifecycle() throws Exception {
        ObjectMapper mapper = mapper();
        AtomicReference<String> canonicalBody = new AtomicReference<>();
        String refundBody = "{\"refund\":{\"id\":\"rf_1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcd\",\"order_id\":\"or_0123456789abcdefghijklmnopqrstuvwxyzABCD\",\"status\":\"pending\",\"settlement\":{\"type\":\"payment_method\",\"payment_method\":{\"id\":\"pm_123\",\"type\":\"mobile_money\",\"mobile_money\":{\"network\":\"mtn\",\"account_number\":\"****7831\",\"last4\":\"7831\"}}},\"total\":{\"currency\":\"ghs\",\"value\":2500},\"line_items\":[{\"id\":\"rli_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMN\",\"order_line_item_id\":\"oli_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMN\",\"order_line_item\":{\"id\":\"oli_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMN\",\"type\":\"product\",\"quantity\":2,\"product\":{\"id\":\"prod_123\",\"name\":\"Premium subscription\"}},\"original_amount_paid\":{\"currency\":\"ghs\",\"value\":5000},\"refund_amount\":{\"currency\":\"ghs\",\"value\":2500}}],\"reason\":\"item_returned\",\"created_at\":\"2026-09-02T10:00:00Z\"}}";
        server.createContext("/refunds/create", exchange -> captureJson(exchange, canonicalBody, refundBody));
        AtomicReference<String> cancelBody = new AtomicReference<>();
        server.createContext("/refunds/cancel", exchange -> captureJson(
                exchange,
                cancelBody,
                refundBody.replace("\"pending\"", "\"canceled\"")
        ));
        server.createContext("/refunds/lookup", new JsonHandler(200, refundBody));
        server.createContext("/refunds/page", new JsonHandler(200, "{\"page\":{\"number\":1,\"refunds\":[],\"size\":0}}"));
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        CreateRefundParams params = CreateRefundParams.builder()
                .orderId("or_0123456789abcdefghijklmnopqrstuvwxyzABCD")
                .reason(RefundReason.ITEM_RETURNED)
                .reasonDetails("Returned unopened")
                .reference("RETURN-2026-0001")
                .requestMeta(RequestMeta.withIdempotencyKey("refund_contract_001"))
                .lineItem(CreateRefundLineItem.builder()
                        .orderLineItemId("oli_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMN")
                        .refundAmount(AmountParams.of(Currency.GHS, 2500))
                        .reason(RefundReason.ITEM_NOT_AS_DESCRIBED)
                        .reasonDetails("Wrong size")
                        .build())
                .build();

        Refund canonical = client.refunds().create(params);
        Refund canceled = client.refunds().cancel(CancelRefundParams.builder()
                .refundId("rf_1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcd")
                .reason("Customer no longer wants the refund")
                .build());
        Refund lookedUp = client.refunds().lookup("rf_1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcd");
        RefundPage page = client.refunds().page(RefundPageParams.builder().pageNumber(1).build());

        assertEquals("rf_1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcd", canonical.id);
        assertEquals(RefundStatus.PENDING, canonical.status);
        RefundPaymentMethodSettlement settlement = assertInstanceOf(RefundPaymentMethodSettlement.class, canonical.settlement);
        RefundSettlementMobileMoneyPaymentMethod method = assertInstanceOf(RefundSettlementMobileMoneyPaymentMethod.class, settlement.paymentMethod);
        assertEquals("****7831", method.mobileMoney.accountNumber);
        RefundProductOrderLineItem lineItem = assertInstanceOf(RefundProductOrderLineItem.class, canonical.lineItems.get(0).orderLineItem);
        assertEquals(2, lineItem.quantity);
        assertEquals("prod_123", lineItem.product.id);
        assertEquals(2500L, canonical.total.value);
        assertEquals(RefundStatus.CANCELED, canceled.status);
        assertEquals("Customer no longer wants the refund", mapper.readTree(cancelBody.get()).get("reason").asText());
        assertEquals(canonical.id, lookedUp.id);
        assertEquals(0, page.size);
        assertEquals("item_returned", mapper.readTree(canonicalBody.get()).get("reason").asText());
        assertEquals("oli_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMN", mapper.readTree(canonicalBody.get()).get("line_items").get(0).get("order_line_item_id").asText());
    }

    @Test
    void appsEndpointsMatchSpec() throws Exception {
        String appBody = "{\"app\":{\"id\":\"app_123\",\"name\":\"My App\",\"created_at\":\"2026-07-10T00:00:00Z\",\"capabilities\":{}}}";
        server.createContext("/apps/create", new JsonHandler(200, appBody));
        server.createContext("/apps/lookup", new JsonHandler(200, appBody));
        server.createContext("/apps/capabilities", new JsonHandler(200, "{\"capabilities\":{\"payments\":{\"status\":\"enabled\",\"status_changed_at\":\"2026-07-10T00:00:00Z\"},\"payouts\":{\"status\":\"restricted\",\"status_reason\":\"setup_incomplete\",\"status_changed_at\":\"2026-07-10T00:00:00Z\",\"requirements\":{\"currently_due\":[{\"code\":\"connect_payout_account\",\"description\":\"Connect a payout account.\",\"due_at\":null}]}}}}"));
        server.createContext("/apps/update", new JsonHandler(200, appBody));
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        App created = client.apps().create(
                CreateAppParams.builder().name("My App").build()
        );
        App lookedUp = client.apps().lookup();
        AppCapabilities capabilities = client.apps().capabilities();
        App updated = client.apps().update(
                UpdateAppParams.builder().alias("my-app").build()
        );

        assertEquals("app_123", created.id);
        assertEquals("app_123", lookedUp.id);
        assertEquals("enabled", capabilities.payments.status);
        assertEquals("connect_payout_account", capabilities.payouts.requirements.currentlyDue.get(0).code);
        assertEquals("app_123", updated.id);
    }

    @Test
    void orderDocumentDeliveryEndpointsMatchSpec() throws Exception {
        String deliveryBody = "{\"order\":{\"id\":\"or_123\"},\"delivery\":{\"document_kind\":\"invoice\",\"document_url\":\"https://pages.inttegro.com/invoices/or_123\",\"sent_channels\":[\"sms\"]}}";
        server.createContext("/orders/send_invoice", new JsonHandler(200, deliveryBody));
        server.createContext("/orders/send_receipt", new JsonHandler(200, deliveryBody));
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);

        OrderDocumentDeliveryResult invoice = client.orders().sendInvoice(
                OrderSendInvoiceParams.builder()
                        .orderId("or_123")
                        .build()
        );
        assertEquals("or_123", invoice.order.id);
        assertEquals("https://pages.inttegro.com/invoices/or_123", invoice.delivery.documentUrl);

        OrderDocumentDeliveryResult receipt = client.orders().sendReceipt(
                OrderSendReceiptParams.builder()
                        .orderId("or_123")
                        .build()
        );
        assertEquals("or_123", receipt.order.id);
    }

    @Test
    void ordersReturnDomainModelsInsteadOfTransportEnvelopes() throws Exception {
        server.createContext(
                "/orders/lookup",
                new JsonHandler(200, "{\"order\":{\"id\":\"or_123\",\"status\":\"paid\"}}")
        );
        server.createContext(
                "/orders/page",
                new JsonHandler(200, "{\"page\":{\"number\":0,\"size\":1,\"orders\":[{\"id\":\"or_123\",\"status\":\"paid\"}]}}")
        );
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);

        Order order = client.orders().lookup("or_123");
        OrderPage page = client.orders().page(OrderPageParams.builder().pageSize(1).build());

        assertEquals("or_123", order.id);
        assertEquals("or_123", page.orders.get(0).id);
    }

    @Test
    void mutatingPostsGenerateRequestMetaIdempotencyKey() throws Exception {
        AtomicReference<String> requestBody = new AtomicReference<>();
        server.createContext("/orders/create", exchange -> {
            requestBody.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            byte[] bytes = "{\"ok\":true}".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        client.request("POST", "/orders/create", Map.of("number", "ORDER-1"), Map.class);

        assertTrue(requestBody.get().contains("\"request_meta\""));
        assertTrue(UUID_V7_PATTERN.matcher(requestBody.get()).find());
    }

    @Test
    void messageTemplatesCreateUsesRequestMetaIdempotencyByDefault() throws Exception {
        AtomicReference<String> requestBody = new AtomicReference<>();
        AtomicReference<String> idempotencyHeader = new AtomicReference<>();
        server.createContext("/message_templates/create", exchange -> {
            idempotencyHeader.set(exchange.getRequestHeaders().getFirst("Idempotency-Key"));
            requestBody.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            byte[] bytes = "{\"message_template\":{\"id\":\"mt_123\",\"name\":\"welcome_sms\"}}".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);
        MessageTemplateSmsContent sms = new MessageTemplateSmsContent();
        sms.messageTemplate = "Welcome {{name}}";
        CreateMessageTemplateParams params = new CreateMessageTemplateParams();
        params.name = "welcome_sms";
        params.channel = MessageTemplateChannel.SMS;
        params.purpose = "marketing";
        params.sms = sms;
        client.messageTemplates().create(params);

        assertNull(idempotencyHeader.get());
        assertTrue(requestBody.get().contains("\"request_meta\""));
        assertTrue(UUID_V7_PATTERN.matcher(requestBody.get()).find());
    }

    @Test
    void productsCoverCurrentSpec() throws Exception {
        String productBody = "{\"product\":{\"id\":\"prod_123\",\"default_unit_price\":{\"id\":\"pr_123\",\"nominal\":{\"currency\":\"ghs\",\"value\":5000}}}}";
        server.createContext("/products/create", new JsonHandler(200, productBody));
        server.createContext("/products/add_price", new JsonHandler(200, "{\"price\":{\"id\":\"pr_123\",\"active\":true,\"type\":\"fixed_amount\",\"fixed_amount\":{\"currency\":\"ghs\",\"value\":5000},\"created_at\":\"2026-09-02T12:00:00Z\"}}"));
        server.createContext("/products/set_default_unit_price", new JsonHandler(200, productBody));
        server.createContext("/products/lookup", new JsonHandler(200, productBody));
        server.createContext("/products/update", new JsonHandler(200, productBody));
        server.createContext("/products/publish", new JsonHandler(200, productBody));
        server.createContext("/products/unpublish", new JsonHandler(200, productBody));
        server.createContext("/products/archive", new JsonHandler(200, productBody));
        server.createContext("/products/page", new JsonHandler(200, "{\"page\":{\"number\":1,\"size\":1,\"products\":[]}}"));
        server.start();

        Client client = new Client("sk_test_123", baseUrl, null);

        CreateProductParams create = new CreateProductParams();
        create.type = ProductType.PHYSICAL;
        create.name = "T-Shirt";
        assertEquals("prod_123", client.products().create(create).id);

        AddProductPriceParams add = new AddProductPriceParams();
        add.productId = "prod_123";
        add.type = com.inttegro.prices.PriceType.FIXED_AMOUNT;
        add.fixedAmount = AmountParams.of(Currency.GHS, 5000);
        add.setAsDefault = true;
        assertEquals("pr_123", client.products().addPrice(add).id);

        SetDefaultUnitPriceParams setDefault = new SetDefaultUnitPriceParams();
        setDefault.productId = "prod_123";
        setDefault.priceId = "pr_123";
        assertEquals("prod_123", client.products().setDefaultUnitPrice(setDefault).id);

        assertEquals("prod_123", client.products().lookup("prod_123").id);
        assertEquals("prod_123", client.products().update(new UpdateProductParams()).id);
        assertEquals("prod_123", client.products().publish("prod_123").id);
        assertEquals("prod_123", client.products().unpublish("prod_123").id);
        assertEquals("prod_123", client.products().archive("prod_123").id);

        PageProductsParams page = new PageProductsParams();
        page.pageNumber = 1;
        page.pageSize = 20;
        assertEquals(1, client.products().page(page).number);
    }

    private static class OkResponse {
        public boolean ok;
    }

    private static ObjectMapper mapper() {
        return new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    private static void captureJson(HttpExchange exchange, AtomicReference<String> target, String responseBody) throws IOException {
        target.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
        byte[] bytes = responseBody.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }

    private static class JsonHandler implements HttpHandler {
        private final int status;
        private final String body;

        JsonHandler(int status, String body) {
            this.status = status;
            this.body = body;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(status, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }

    private static final class RecordingSpanExporter implements SpanExporter {
        private final List<SpanData> spans = new ArrayList<>();

        @Override
        public CompletableResultCode export(Collection<SpanData> spans) {
            this.spans.addAll(spans);
            return CompletableResultCode.ofSuccess();
        }

        @Override
        public CompletableResultCode flush() {
            return CompletableResultCode.ofSuccess();
        }

        @Override
        public CompletableResultCode shutdown() {
            return CompletableResultCode.ofSuccess();
        }
    }
}
