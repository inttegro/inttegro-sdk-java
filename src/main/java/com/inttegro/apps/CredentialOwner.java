package com.inttegro.apps;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum CredentialOwner {
    @JsonProperty("child") CHILD,
    @JsonProperty("parent") PARENT
}
