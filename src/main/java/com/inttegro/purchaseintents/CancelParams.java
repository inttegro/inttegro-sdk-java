package com.inttegro.purchaseintents;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class CancelParams {
    public String id;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final CancelParams params = new CancelParams();
        public Builder id(String id) { params.id = id; return this; }
        public CancelParams build() { return params; }
    }
}
