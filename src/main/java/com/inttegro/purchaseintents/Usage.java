package com.inttegro.purchaseintents;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Usage {
    @JsonProperty("single_use")
    public Boolean singleUse;
    @JsonProperty("multi_use")
    public Boolean multiUse;
    public UsageOrder order;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Usage usage = new Usage();
        public Builder singleUse(Boolean singleUse) { usage.singleUse = singleUse; return this; }
        public Builder multiUse(Boolean multiUse) { usage.multiUse = multiUse; return this; }
        public Builder order(UsageOrder order) { usage.order = order; return this; }
        public Usage build() { return usage; }
    }
}
