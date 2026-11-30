package com.inttegro.payouts;

/** Typed payout amount limits. */
public final class PayoutLimitsInput {
    public PayoutAmountLimitsInput amount;
    public PayoutLimitsInput() {}
    public PayoutLimitsInput(PayoutAmountLimitsInput amount) { this.amount = amount; }
}
