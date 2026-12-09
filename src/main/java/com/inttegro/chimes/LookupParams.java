package com.inttegro.chimes;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class LookupParams {
    @JsonProperty("chime_id") public String chimeId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LookupParams params = new LookupParams();
        public Builder chimeId(String chimeId) { params.chimeId = chimeId; return this; }
        public LookupParams build() { return params; }
    }
}
