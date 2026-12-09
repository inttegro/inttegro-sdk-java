package com.inttegro.purchaseintents;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateParams {
    public ProductSelector product;
    @JsonProperty("product_id")
    public String productId;
    public PriceSelector price;
    @JsonProperty("price_id")
    public String priceId;
    public Quantity quantity;
    public Usage usage;
    @JsonProperty("expires_at")
    public OffsetDateTime expiresAt;
    public Presentation presentation;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final CreateParams params = new CreateParams();
        public Builder product(ProductSelector product) { params.product = product; return this; }
        public Builder productId(String productId) { params.productId = productId; return this; }
        public Builder price(PriceSelector price) { params.price = price; return this; }
        public Builder priceId(String priceId) { params.priceId = priceId; return this; }
        public Builder quantity(Quantity quantity) { params.quantity = quantity; return this; }
        public Builder usage(Usage usage) { params.usage = usage; return this; }
        public Builder expiresAt(OffsetDateTime expiresAt) { params.expiresAt = expiresAt; return this; }
        public Builder presentation(Presentation presentation) { params.presentation = presentation; return this; }
        public CreateParams build() { return params; }
    }
}
