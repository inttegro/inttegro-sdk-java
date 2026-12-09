package com.inttegro.files;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum Delivery {
    @JsonProperty("stream") STREAM,
    @JsonProperty("redirect") REDIRECT
}
