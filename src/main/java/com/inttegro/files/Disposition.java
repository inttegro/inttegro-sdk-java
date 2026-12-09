package com.inttegro.files;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum Disposition {
    @JsonProperty("attachment") ATTACHMENT,
    @JsonProperty("inline") INLINE
}
