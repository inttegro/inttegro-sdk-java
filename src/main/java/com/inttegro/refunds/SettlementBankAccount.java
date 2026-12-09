package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class SettlementBankAccount {
    public String type;
    @JsonProperty("ghana_bank_account") public SettlementGhanaBankAccount ghanaBankAccount;
}
