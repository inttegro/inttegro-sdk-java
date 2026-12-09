package com.inttegro.payouts;

/** Request for updating the application's payout amount limits. */
public final class SetLimitsRequest {
    /** Payout limit values to apply. */
    public LimitsInput limits;
    public SetLimitsRequest() {}
    public SetLimitsRequest(LimitsInput limits) { this.limits = limits; }
}
