package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.money.Amount;

public class DiscountCondition {
    public String type;
    @JsonProperty("minimum_order_amount") public MinimumOrderAmount minimumOrderAmount;

    public static class MinimumOrderAmount {
        public Amount amount;
    }
}
