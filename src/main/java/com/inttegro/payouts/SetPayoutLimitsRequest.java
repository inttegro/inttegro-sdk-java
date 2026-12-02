package com.inttegro.payouts;

/** Request for updating the application's payout amount limits. */
public final class SetPayoutLimitsRequest {
    /** Payout limit values to apply. */
    public PayoutLimitsInput limits;
    public SetPayoutLimitsRequest() {}
    public SetPayoutLimitsRequest(PayoutLimitsInput limits) { this.limits = limits; }
}
