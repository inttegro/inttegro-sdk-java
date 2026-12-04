package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.money.Amount;

public class DiscountBenefit {
    public String type;
    @JsonProperty("percent_off") public PercentOff percentOff;
    @JsonProperty("amount_off") public AmountOff amountOff;

    public static class PercentOff {
        public String percentage;
        @JsonProperty("maximum_amount") public Amount maximumAmount;
    }

    public static class AmountOff {
        public Amount amount;
        public String application;
    }
}
