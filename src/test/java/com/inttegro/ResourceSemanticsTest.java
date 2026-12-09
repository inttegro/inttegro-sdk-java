package com.inttegro;

import com.inttegro.orders.Order;
import com.inttegro.customers.Customer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inttegro.paymentmethods.PaymentMethod;
import com.inttegro.payments.Payment;
import com.inttegro.payments.NextAction;
import com.inttegro.payments.NextActionType;
import com.inttegro.products.Product;
import com.inttegro.purchaseintents.PurchaseIntent;
import com.inttegro.purchaseintents.Usage;
import com.inttegro.purchaseintents.UsageOrder;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ResourceSemanticsTest {
    @Test
    void customerFingerprintIsRequiredAndRoundTrips() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Customer customer = mapper.readValue("{\"id\":\"cu_1\",\"fingerprint\":\"cfp_v1_app_buyer\"}", Customer.class);
        assertEquals("cfp_v1_app_buyer", customer.fingerprint);
        assertTrue(mapper.writeValueAsString(customer).contains("\"fingerprint\":\"cfp_v1_app_buyer\""));
    }

    @Test
    void answersPaymentAndOrderQuestions() {
        NextAction action = new NextAction();
        action.type = NextActionType.REDIRECT;
        Payment payment = new Payment();
        payment.status = com.inttegro.payments.Status.REQUIRES_ACTION;
        payment.nextAction = action;
        Order order = new Order();
        order.status = com.inttegro.orders.Status.REQUIRES_PAYMENT;
        order.payment = payment;

        assertTrue(payment.requiresAction());
        assertFalse(payment.isTerminal());
        assertSame(action, payment.requiredAction());
        assertTrue(order.requiresPayment());
        assertSame(action, order.requiredPaymentAction());
    }

    @Test
    void answersCatalogAndPaymentMethodQuestions() {
        UsageOrder usedOrder = new UsageOrder();
        usedOrder.id = "or_123";
        Usage usage = Usage.builder().singleUse(true).order(usedOrder).build();
        PurchaseIntent intent = new PurchaseIntent();
        intent.status = com.inttegro.purchaseintents.Status.USED;
        intent.usage = usage;

        Product product = new Product();
        product.active = true;
        product.publishedAt = OffsetDateTime.now();
        PaymentMethod method = new PaymentMethod();
        method.active = true;
        method.verifiedAt = OffsetDateTime.now();

        assertTrue(intent.isSingleUse());
        assertEquals("or_123", intent.usedOrderId());
        assertTrue(product.isPublished());
        assertTrue(product.wasEverPublished());
        assertTrue(method.isVerified());
        assertTrue(method.isReusable());
    }
}
