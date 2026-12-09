package com.inttegro.purchaseintents;

import com.inttegro.prices.Params;

/** Optional comparison price supplied when creating a purchase intent. */
public class OriginalPriceParams {
    public String id;
    public Params nominal;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final OriginalPriceParams price = new OriginalPriceParams();
        public Builder id(String id) { price.id = id; return this; }
        public Builder nominal(Params nominal) { price.nominal = nominal; return this; }
        public OriginalPriceParams build() { return price; }
    }
}
