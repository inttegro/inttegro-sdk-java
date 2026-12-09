package com.inttegro.messages;

import java.util.List;

public final class UpdateParams {
    public String id;
    public String name;
    public String about;
    public Channel channel;
    public String purpose;
    public String locale;
    public List<Variable> variables;
    public SmsContent sms;
    public EmailContent email;
    public List<String> attachments;
}
