package com.inttegro.purchaseintents;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Customer-facing presentation settings for a purchase intent. */
public class Presentation {
    @JsonProperty("buy_page")
    public BuyPagePresentation buyPage;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Presentation value = new Presentation();
        public Builder buyPage(BuyPagePresentation buyPage) { value.buyPage = buyPage; return this; }
        public Presentation build() { return value; }
    }
}
