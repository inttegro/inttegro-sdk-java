package com.inttegro.payouts;

/** Typed payout limits to update. */
public final class LimitsInput {
    /** Inclusive amount ranges keyed by supported currency. */
    public AmountLimitsInput amount;
    public LimitsInput() {}
    public LimitsInput(AmountLimitsInput amount) { this.amount = amount; }
}
