package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = OfflineSettlement.class, name = "offline"),
        @JsonSubTypes.Type(value = PaymentMethodSettlement.class, name = "payment_method")
})
public abstract class Settlement {}
