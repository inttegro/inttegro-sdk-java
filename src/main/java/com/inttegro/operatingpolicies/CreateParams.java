package com.inttegro.operatingpolicies;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreateParams(
        String name,
        String description,
        CapabilitiesInput capabilities
) {}
