package com.inttegro.apps;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Direct placement relationship returned when a child application is created. */
public class Relationship {
    public String id;
    public RelationshipKind kind;
    public RelationshipParent parent;
    public RelationshipStatus status;
    @JsonProperty("created_at") public OffsetDateTime createdAt;
}
