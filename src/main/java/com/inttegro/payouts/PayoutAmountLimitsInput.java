package com.inttegro.payouts;

/** Closed currency-specific payout-limit input. */
public final class PayoutAmountLimitsInput {
    public PayoutAmountRangeInput ghs;
    public PayoutAmountLimitsInput() {}
    public PayoutAmountLimitsInput(PayoutAmountRangeInput ghs) { this.ghs = ghs; }
}
