package com.inttegro.payments;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ConfirmationChannel {
    @JsonProperty("sms") SMS,
    @JsonProperty("email") EMAIL,
    @JsonProperty("push") PUSH
}
