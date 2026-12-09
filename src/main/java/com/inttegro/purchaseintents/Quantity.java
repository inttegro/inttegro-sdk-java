package com.inttegro.purchaseintents;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Quantity {
    public Integer min;
    public Integer max;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Quantity quantity = new Quantity();
        public Builder min(Integer min) { quantity.min = min; return this; }
        public Builder max(Integer max) { quantity.max = max; return this; }
        public Quantity build() { return quantity; }
    }
}
