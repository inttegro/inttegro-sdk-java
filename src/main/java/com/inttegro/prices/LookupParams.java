package com.inttegro.prices;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LookupParams {
    @JsonProperty("price_id")
    public String priceId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LookupParams params = new LookupParams();
        public Builder priceId(String priceId) { params.priceId = priceId; return this; }
        public LookupParams build() { return params; }
    }
}
