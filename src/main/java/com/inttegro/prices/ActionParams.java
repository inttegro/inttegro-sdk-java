package com.inttegro.prices;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ActionParams {
    @JsonProperty("price_id")
    public String priceId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ActionParams params = new ActionParams();
        public Builder priceId(String priceId) { params.priceId = priceId; return this; }
        public ActionParams build() { return params; }
    }
}
