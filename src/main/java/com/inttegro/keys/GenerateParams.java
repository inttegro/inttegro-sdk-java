package com.inttegro.keys;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class GenerateParams {
    public String label;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final GenerateParams params = new GenerateParams();
        public Builder label(String label) { params.label = label; return this; }
        public GenerateParams build() { return params; }
    }
}
