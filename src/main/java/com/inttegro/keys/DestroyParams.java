package com.inttegro.keys;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class DestroyParams {
    @JsonProperty("secret_key_id")
    public String secretKeyId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final DestroyParams params = new DestroyParams();
        public Builder secretKeyId(String secretKeyId) { params.secretKeyId = secretKeyId; return this; }
        public DestroyParams build() { return params; }
    }
}
