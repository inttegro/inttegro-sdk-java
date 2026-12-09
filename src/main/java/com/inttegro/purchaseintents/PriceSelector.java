package com.inttegro.purchaseintents;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.prices.Params;

public class PriceSelector {
    public String id;
    public Params nominal;
    public OriginalPriceParams original;
    @JsonProperty("original_id")
    public String originalId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final PriceSelector price = new PriceSelector();
        public Builder id(String id) { price.id = id; return this; }
        public Builder nominal(Params nominal) { price.nominal = nominal; return this; }
        public Builder original(OriginalPriceParams original) { price.original = original; return this; }
        public Builder originalId(String originalId) { price.originalId = originalId; return this; }
        public PriceSelector build() { return price; }
    }
}
