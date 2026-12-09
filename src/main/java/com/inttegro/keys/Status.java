package com.inttegro.keys;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum Status {
    @JsonProperty("active") ACTIVE,
    @JsonProperty("revoked") REVOKED,
    @JsonProperty("expired") EXPIRED
}
