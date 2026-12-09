package com.inttegro.purchaseintents;

/** Presentation settings for the hosted Buy page. */
public class BuyPagePresentation {
    public BuyPageText text;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final BuyPagePresentation value = new BuyPagePresentation();
        public Builder text(BuyPageText text) { value.text = text; return this; }
        public BuyPagePresentation build() { return value; }
    }
}
