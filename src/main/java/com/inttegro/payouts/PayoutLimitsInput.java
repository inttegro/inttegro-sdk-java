package com.inttegro.payouts;

/** Typed payout limits to update. */
public final class PayoutLimitsInput {
    /** Inclusive amount ranges keyed by supported currency. */
    public PayoutAmountLimitsInput amount;
    public PayoutLimitsInput() {}
    public PayoutLimitsInput(PayoutAmountLimitsInput amount) { this.amount = amount; }
}
