package com.inttegro.financialaccounts;

import com.inttegro.CustomDataInput;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.bankaccounts.BankAccount;
import com.inttegro.bankaccounts.Owner;
import com.inttegro.wallets.Wallet;

public class CreateParams {
    public String label;
    public Type type;
    public String reference;
    public String currency;
    public String description;
    @JsonProperty("pull_configuration") public PullPushConfig pullConfiguration;
    @JsonProperty("push_configuration") public PullPushConfig pushConfiguration;
    public Wallet wallet;
    @JsonProperty("bank_account") public BankAccount bankAccount;
    @JsonProperty("dosh_account") public DoshAccount doshAccount;
    @JsonProperty("custom_data") public CustomDataInput customData;
    public Owner owner;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final CreateParams params = new CreateParams();
        public Builder label(String label) { params.label = label; return this; }
        public Builder type(Type type) { params.type = type; return this; }
        public Builder reference(String reference) { params.reference = reference; return this; }
        public Builder currency(String currency) { params.currency = currency; return this; }
        public Builder description(String description) { params.description = description; return this; }
        public Builder pullConfiguration(PullPushConfig pullConfiguration) { params.pullConfiguration = pullConfiguration; return this; }
        public Builder pushConfiguration(PullPushConfig pushConfiguration) { params.pushConfiguration = pushConfiguration; return this; }
        public Builder wallet(Wallet wallet) { params.wallet = wallet; return this; }
        public Builder bankAccount(BankAccount bankAccount) { params.bankAccount = bankAccount; return this; }
        public Builder doshAccount(DoshAccount doshAccount) { params.doshAccount = doshAccount; return this; }
        public Builder customData(CustomDataInput customData) { params.customData = customData; return this; }
        public Builder owner(Owner owner) { params.owner = owner; return this; }
        public CreateParams build() { return params; }
    }
}
