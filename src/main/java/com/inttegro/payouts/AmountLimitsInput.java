package com.inttegro.payouts;

/** Currency-specific amount ranges accepted by the payout limits operation. */
public final class AmountLimitsInput {
    /** Inclusive range for Ghana cedi payouts. */
    public AmountRangeInput ghs;
    public AmountLimitsInput() {}
    public AmountLimitsInput(AmountRangeInput ghs) { this.ghs = ghs; }
}
