package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.CustomData;
import java.time.OffsetDateTime;
import java.util.List;

public class Coupon {
    public String id;
    public String code;
    public OfferProfile profile;
    public String reference;
    public Boolean active;
    public List<CouponBenefit> benefits;
    @JsonProperty("promo_defaults") public CouponPromoDefaults promoDefaults;
    @JsonProperty("custom_data") public CustomData customData;
    @JsonProperty("created_at") public OffsetDateTime createdAt;
    @JsonProperty("updated_at") public OffsetDateTime updatedAt;
    @JsonProperty("archived_at") public OffsetDateTime archivedAt;
}
