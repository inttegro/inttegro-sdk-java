package com.inttegro.orders;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.customers.BillingDetails;
import com.inttegro.customers.Data;
import com.inttegro.customers.Shipping;
import com.inttegro.paymentmethods.PaymentMethod;
import com.inttegro.refunds.Refund;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class DocumentDelivery {
    @JsonProperty("document_kind") public DocumentKind documentKind;
    @JsonProperty("document_url") public String documentUrl;
    @JsonProperty("sent_channels") public List<DeliveryChannel> sentChannels;
    @JsonProperty("failed_channels") public List<DeliveryChannel> failedChannels;
    public List<DocumentDeliveryAttempt> deliveries;
    public List<DocumentDeliveryAttempt> failures;
}
