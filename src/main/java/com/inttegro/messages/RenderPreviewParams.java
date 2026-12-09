package com.inttegro.messages;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class RenderPreviewParams {
    @JsonProperty("message_template") public Reference messageTemplate;
}
