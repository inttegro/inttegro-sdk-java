package com.inttegro.chimes;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class Recipient {
    public RecipientType type;
    public String name;
    public Phone phone;
    public Email email;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Recipient recipient = new Recipient();
        public Builder type(RecipientType type) { recipient.type = type; return this; }
        public Builder name(String name) { recipient.name = name; return this; }
        public Builder phone(Phone phone) { recipient.phone = phone; return this; }
        public Builder email(Email email) { recipient.email = email; return this; }
        public Recipient build() { return recipient; }
    }
}
