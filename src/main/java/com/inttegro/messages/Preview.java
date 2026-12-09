package com.inttegro.messages;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class Preview {
    @JsonProperty("message_template") public MessageTemplate messageTemplate;
    public Rendered rendered;
}
