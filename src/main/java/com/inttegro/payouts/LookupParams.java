package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class LookupParams {
    @JsonProperty("payout_id") public String payoutId;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final LookupParams params = new LookupParams();
        public Builder payoutId(String payoutId) { params.payoutId = payoutId; return this; }
        public LookupParams build() { return params; }
    }
}
