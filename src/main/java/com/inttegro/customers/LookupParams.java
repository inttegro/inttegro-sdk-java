package com.inttegro.customers;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class LookupParams {
    @JsonProperty("customer_id")
    public String customerId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LookupParams params = new LookupParams();
        public Builder customerId(String customerId) { params.customerId = customerId; return this; }
        public LookupParams build() { return params; }
    }
}
