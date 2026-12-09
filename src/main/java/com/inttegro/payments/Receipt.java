package com.inttegro.payments;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.orders.DocumentDeliverySummary;

/** Receipt issued for a paid order payment. */
public class Receipt {
    public String number;
    public ReceiptFormat format;
    @JsonProperty("delivery_summary") public DocumentDeliverySummary deliverySummary;
}
