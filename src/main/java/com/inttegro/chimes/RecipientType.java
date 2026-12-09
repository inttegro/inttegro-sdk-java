package com.inttegro.chimes;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum RecipientType {
    @JsonProperty("phone") PHONE,
    @JsonProperty("email") EMAIL
}
