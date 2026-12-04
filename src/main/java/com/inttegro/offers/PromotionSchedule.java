package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

public class PromotionSchedule {
    @JsonProperty("starts_at") public OffsetDateTime startsAt;
    @JsonProperty("ends_at") public OffsetDateTime endsAt;
    public String visibility;
}
