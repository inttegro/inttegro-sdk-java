package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LookupParams {
    @JsonProperty("refund_id") public String refundId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LookupParams params = new LookupParams();
        public Builder refundId(String refundId) { params.refundId = refundId; return this; }
        public LookupParams build() { return params; }
    }
}
