package com.inttegro.payouts;

/** Currency-specific amount ranges accepted by the payout limits operation. */
public final class PayoutAmountLimitsInput {
    /** Inclusive range for Ghana cedi payouts. */
    public PayoutAmountRangeInput ghs;
    public PayoutAmountLimitsInput() {}
    public PayoutAmountLimitsInput(PayoutAmountRangeInput ghs) { this.ghs = ghs; }
}
