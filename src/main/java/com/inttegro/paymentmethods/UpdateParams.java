package com.inttegro.paymentmethods;

import com.inttegro.CustomDataPatch;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class UpdateParams {
    @JsonProperty("payment_method_id")
    public String paymentMethodId;
    @JsonProperty("custom_data")
    public CustomDataPatch customData;
    public Boolean active;
    public Boolean archived;
    public Owner owner;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final UpdateParams params = new UpdateParams();
        public Builder paymentMethodId(String paymentMethodId) { params.paymentMethodId = paymentMethodId; return this; }
        public Builder customData(CustomDataPatch customData) { params.customData = customData; return this; }
        public Builder active(Boolean active) { params.active = active; return this; }
        public Builder archived(Boolean archived) { params.archived = archived; return this; }
        public Builder owner(Owner owner) { params.owner = owner; return this; }
        public UpdateParams build() { return params; }
    }
}
