package com.inttegro.financialaccounts;

import com.inttegro.CustomDataPatch;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.bankaccounts.Owner;
import java.util.Map;

public class UpdateParams {
    @JsonProperty("account_id") public String accountId;
    public String label;
    public String description;
    public String reference;
    @JsonProperty("custom_data") public CustomDataPatch customData;
    public Owner owner;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final UpdateParams params = new UpdateParams();
        public Builder accountId(String accountId) { params.accountId = accountId; return this; }
        public Builder label(String label) { params.label = label; return this; }
        public Builder description(String description) { params.description = description; return this; }
        public Builder reference(String reference) { params.reference = reference; return this; }
        public Builder customData(CustomDataPatch customData) { params.customData = customData; return this; }
        public Builder owner(Owner owner) { params.owner = owner; return this; }
        public UpdateParams build() { return params; }
    }
}
