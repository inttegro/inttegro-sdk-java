package com.inttegro.bankaccounts;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BankAccount {
    public String id;
    public Type type;
    @JsonProperty("ghana_bank_account") public GhanaBankAccount ghanaBankAccount;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final BankAccount config = new BankAccount();
        public Builder id(String id) { config.id = id; return this; }
        public Builder type(Type type) { config.type = type; return this; }
        public Builder ghanaBankAccount(GhanaBankAccount ghanaBankAccount) { config.ghanaBankAccount = ghanaBankAccount; return this; }
        public BankAccount build() { return config; }
    }
}
