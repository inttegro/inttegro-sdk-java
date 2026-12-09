package com.inttegro.payouts;

/** Caller-safe information about a terminal payout failure. */
public class Failure {
    public String detail;
    public FailureReason reason;
    public boolean retryable;
}
