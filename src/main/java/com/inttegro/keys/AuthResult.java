package com.inttegro.keys;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum AuthResult {
    @JsonProperty("succeeded") SUCCEEDED,
    @JsonProperty("failed") FAILED
}
