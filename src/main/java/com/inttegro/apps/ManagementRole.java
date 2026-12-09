package com.inttegro.apps;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ManagementRole {
    @JsonProperty("parent") PARENT,
    @JsonProperty("child") CHILD
}
