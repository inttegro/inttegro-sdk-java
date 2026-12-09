package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class CancelParams {
    @JsonProperty("payout_id") public String payoutId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final CancelParams params = new CancelParams();
        public Builder payoutId(String payoutId) { params.payoutId = payoutId; return this; }
        public CancelParams build() { return params; }
    }
}
