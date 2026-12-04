package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.money.Amount;

public class CouponBenefit {
    public String type;
    @JsonProperty("percent_off") public PercentOff percentOff;
    @JsonProperty("amount_off") public AmountOff amountOff;

    public static class PercentOff {
        public String percentage;
    }

    public static class AmountOff {
        public Amount amount;
    }
}
