package com.inttegro.apps;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.childrenpolicies.ChildrenPolicy;
import com.inttegro.operatingpolicies.ApplicationPolicy;

public class App {
    public String id;
    public String name;
    public String alias;
    public String description;
    @JsonProperty("created_at") public OffsetDateTime createdAt;
    @JsonProperty("updated_at") public OffsetDateTime updatedAt;
    @JsonProperty("archived_at") public OffsetDateTime archivedAt;
    public CapabilityProjection capabilities;
    @JsonProperty("children_policy") public ChildrenPolicy childrenPolicy;
    public Relationship relationship;
    @JsonProperty("operating_policy") public ApplicationPolicy operatingPolicy;
}
