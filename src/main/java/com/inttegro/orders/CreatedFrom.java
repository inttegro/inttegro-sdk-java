package com.inttegro.orders;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreatedFrom {
    public String source;
    @JsonProperty("resource_type") public CreatedFromResourceType resourceType;
    @JsonProperty("resource_id") public String resourceId;
}
