package com.inttegro.payouts;

/** Complete request for setting payout limits. */
public final class SetPayoutLimitsRequest {
    public PayoutLimitsInput limits;
    public SetPayoutLimitsRequest() {}
    public SetPayoutLimitsRequest(PayoutLimitsInput limits) { this.limits = limits; }
}
