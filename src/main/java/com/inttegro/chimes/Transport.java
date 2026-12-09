package com.inttegro.chimes;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum Transport {
    @JsonProperty("sms") SMS,
    @JsonProperty("email") EMAIL
}
