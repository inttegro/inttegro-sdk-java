package com.inttegro.payouts;

/**
 * Inclusive GHS payout range expressed in pesewas.
 * The minimum must not exceed the maximum.
 */
public final class PayoutAmountRangeInput {
    /** Smallest permitted payout amount, in pesewas. */
    public long min;
    /** Largest permitted payout amount, in pesewas. */
    public long max;
    public PayoutAmountRangeInput() {}
    public PayoutAmountRangeInput(long min, long max) { this.min = min; this.max = max; }
}
