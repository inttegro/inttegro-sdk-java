package com.inttegro.payouts;

/**
 * Inclusive GHS payout range expressed in pesewas.
 * The minimum must not exceed the maximum.
 */
public final class AmountRangeInput {
    /** Smallest permitted payout amount, in pesewas. */
    public long min;
    /** Largest permitted payout amount, in pesewas. */
    public long max;
    public AmountRangeInput() {}
    public AmountRangeInput(long min, long max) { this.min = min; this.max = max; }
}
