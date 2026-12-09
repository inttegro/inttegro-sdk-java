package com.inttegro.messages;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class RenderedEmail {
    public String subject;
    public String text;
    public String html;
    public Mailbox from;
    @JsonProperty("reply_to") public Mailbox replyTo;
    public Headers headers;
    public SafetyResult safety;
}
