package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

public class PromotionScheduleAdjustment {
    public String id;
    @JsonProperty("previous_ends_at") public OffsetDateTime previousEndsAt;
    @JsonProperty("ends_at") public OffsetDateTime endsAt;
    public String direction;
    public String reason;
    @JsonProperty("created_at") public OffsetDateTime createdAt;
}
