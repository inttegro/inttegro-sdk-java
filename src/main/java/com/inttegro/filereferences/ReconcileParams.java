package com.inttegro.filereferences;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class ReconcileParams {
    @JsonProperty("resource_type")
    public String resourceType;
    @JsonProperty("resource_id")
    public String resourceId;
    public List<Input> references;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ReconcileParams params = new ReconcileParams();
        public Builder resourceType(String resourceType) { params.resourceType = resourceType; return this; }
        public Builder resourceId(String resourceId) { params.resourceId = resourceId; return this; }
        public Builder references(List<Input> references) { params.references = references; return this; }
        public ReconcileParams build() { return params; }
    }
}
