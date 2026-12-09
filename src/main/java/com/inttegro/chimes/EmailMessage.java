package com.inttegro.chimes;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.JsonData;
import com.inttegro.messages.Headers;
import com.inttegro.messages.Mailbox;
import com.inttegro.messages.SafetyResult;

public final class EmailMessage {
    public String subject;
    public String text;
    public String html;
    public Mailbox from;
    @JsonProperty("reply_to") public Mailbox replyTo;
    public Headers headers;
    public SafetyResult safety;
    public JsonData schema;
}
