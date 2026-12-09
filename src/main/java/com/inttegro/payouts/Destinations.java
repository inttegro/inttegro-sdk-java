package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Supported currency-to-financial-account payout assignments. */
public final class Destinations {
    /** Financial account that receives Ghana cedi payouts. */
    @JsonProperty("ghs") public String ghs;

    public Destinations() {}

    public static Destinations ghs(String financialAccountId) {
        Destinations destinations = new Destinations();
        destinations.ghs = financialAccountId;
        return destinations;
    }
}
