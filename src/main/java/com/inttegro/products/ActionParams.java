package com.inttegro.products;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class ActionParams {
    @JsonProperty("product_id")
    public String productId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ActionParams params = new ActionParams();
        public Builder productId(String productId) { params.productId = productId; return this; }
        public ActionParams build() { return params; }
    }
}
