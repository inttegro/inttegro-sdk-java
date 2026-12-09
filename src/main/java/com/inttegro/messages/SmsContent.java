package com.inttegro.messages;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class SmsContent {
    @JsonProperty("message_template") public String messageTemplate;
}
