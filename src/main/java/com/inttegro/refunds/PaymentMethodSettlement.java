package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class PaymentMethodSettlement extends Settlement {
    @JsonProperty("payment_method") public SettlementPaymentMethod paymentMethod;
}
