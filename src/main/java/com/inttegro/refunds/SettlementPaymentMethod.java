package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = SettlementMobileMoneyPaymentMethod.class, name = "mobile_money"),
        @JsonSubTypes.Type(value = SettlementBankAccountPaymentMethod.class, name = "bank_account")
})
public abstract class SettlementPaymentMethod {
    public String id;
}
