package com.inttegro.otp;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class Verification {
    public Transaction transaction;
    @JsonProperty("verification_attempt") public VerificationAttempt verificationAttempt;
}
