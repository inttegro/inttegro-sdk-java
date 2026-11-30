package com.inttegro.payouts;

/** Inclusive GHS payout range expressed in pesewas. */
public final class PayoutAmountRangeInput {
    public long min;
    public long max;
    public PayoutAmountRangeInput() {}
    public PayoutAmountRangeInput(long min, long max) { this.min = min; this.max = max; }
}
