package com.inttegro.otp;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum VerificationVerdict {
    @JsonProperty("fail") FAIL,
    @JsonProperty("pass") PASS
}
