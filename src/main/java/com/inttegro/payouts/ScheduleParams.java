package com.inttegro.payouts;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class ScheduleParams {
    @JsonProperty("destination_id") public String destinationId;
    @JsonProperty("execute_after") public OffsetDateTime executeAfter;
    @JsonProperty("max_amount") public Long maxAmount;
    public String reference;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final ScheduleParams params = new ScheduleParams();
        public Builder destinationId(String destinationId) { params.destinationId = destinationId; return this; }
        public Builder executeAfter(OffsetDateTime executeAfter) { params.executeAfter = executeAfter; return this; }
        public Builder maxAmount(Long maxAmount) { params.maxAmount = maxAmount; return this; }
        public Builder reference(String reference) { params.reference = reference; return this; }
        public ScheduleParams build() { return params; }
    }
}
