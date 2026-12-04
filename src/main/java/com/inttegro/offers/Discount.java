package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.CustomData;
import java.time.OffsetDateTime;
import java.util.List;

public class Discount {
    public String id;
    public OfferProfile profile;
    public String reference;
    public List<DiscountCondition> conditions;
    @JsonProperty("applies_to") public List<DiscountAppliesTo> appliesTo;
    public DiscountBenefit benefit;
    public Boolean active;
    @JsonProperty("custom_data") public CustomData customData;
    @JsonProperty("created_at") public OffsetDateTime createdAt;
    @JsonProperty("updated_at") public OffsetDateTime updatedAt;
    @JsonProperty("archived_at") public OffsetDateTime archivedAt;
}
