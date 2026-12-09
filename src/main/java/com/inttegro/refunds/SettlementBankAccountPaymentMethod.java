package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class SettlementBankAccountPaymentMethod extends SettlementPaymentMethod {
    @JsonProperty("bank_account") public SettlementBankAccount bankAccount;
}
