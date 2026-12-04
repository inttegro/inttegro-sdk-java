package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.CustomData;
import java.time.OffsetDateTime;
import java.util.List;

public class Promotion {
    public String id;
    public String type;
    public PromotionTarget coupon;
    public PromotionTarget discount;
    public OfferProfile profile;
    public PromotionSchedule schedule;
    public PromotionActivation activation;
    public Integer priority;
    public String status;
    @JsonProperty("custom_data") public CustomData customData;
    @JsonProperty("schedule_adjustments") public List<PromotionScheduleAdjustment> scheduleAdjustments;
    @JsonProperty("created_at") public OffsetDateTime createdAt;
    @JsonProperty("updated_at") public OffsetDateTime updatedAt;
    @JsonProperty("first_activated_at") public OffsetDateTime firstActivatedAt;
    @JsonProperty("activated_at") public OffsetDateTime activatedAt;
    @JsonProperty("deactivated_at") public OffsetDateTime deactivatedAt;
    @JsonProperty("archived_at") public OffsetDateTime archivedAt;
}
