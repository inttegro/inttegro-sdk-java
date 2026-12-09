package com.inttegro.messages;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class EmailContent {
    public String subject;
    public String html;
    public Mailbox from;
    @JsonProperty("reply_to") public Mailbox replyTo;
    public Headers headers;
}
