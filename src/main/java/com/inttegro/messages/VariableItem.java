package com.inttegro.messages;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.JsonValue;

public final class VariableItem {
    public String name;
    public VariableItemType type;
    public Boolean required;
    @JsonProperty("default") public JsonValue defaultValue;
    public String about;
}
