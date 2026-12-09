package com.inttegro.purchaseintents;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class LookupParams {
    public String id;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LookupParams params = new LookupParams();
        public Builder id(String id) { params.id = id; return this; }
        public LookupParams build() { return params; }
    }
}
