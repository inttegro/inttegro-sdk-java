package com.inttegro.purchaseintents;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class UpdateParams {
    public String id;
    public Quantity quantity;
    @JsonProperty("expires_at")
    public OffsetDateTime expiresAt;
    public Boolean reactivate;
    public Presentation presentation;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final UpdateParams params = new UpdateParams();
        public Builder id(String id) { params.id = id; return this; }
        public Builder quantity(Quantity quantity) { params.quantity = quantity; return this; }
        public Builder expiresAt(OffsetDateTime expiresAt) { params.expiresAt = expiresAt; return this; }
        public Builder reactivate(Boolean reactivate) { params.reactivate = reactivate; return this; }
        public Builder presentation(Presentation presentation) { params.presentation = presentation; return this; }
        public UpdateParams build() { return params; }
    }
}
