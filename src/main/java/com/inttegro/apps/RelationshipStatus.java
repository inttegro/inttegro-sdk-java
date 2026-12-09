package com.inttegro.apps;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum RelationshipStatus {
    @JsonProperty("active") ACTIVE,
    @JsonProperty("inactive") INACTIVE,
    @JsonProperty("suspended") SUSPENDED,
    @JsonProperty("revoked") REVOKED
}
