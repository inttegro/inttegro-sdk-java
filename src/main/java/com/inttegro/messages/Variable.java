package com.inttegro.messages;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.JsonValue;
import java.util.List;

public final class Variable {
    public String name;
    public VariableType type;
    public Boolean required;
    @JsonProperty("default") public JsonValue defaultValue;
    public String about;
    public List<VariableItem> items;
}
