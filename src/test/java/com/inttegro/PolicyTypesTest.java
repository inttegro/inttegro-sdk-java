package com.inttegro;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inttegro.apps.CreateParams;
import com.inttegro.operatingpolicies.CapabilitiesInput;
import com.inttegro.operatingpolicies.Selection;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PolicyTypesTest {
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void appOperatingPolicySelectionsUseThePublicWireShape() {
        CreateParams named = CreateParams.builder()
                .name("Child")
                .operatingPolicy(Selection.byId("op_123"))
                .build();
        JsonNode namedJson = mapper.valueToTree(named);
        assertEquals("op_123", namedJson.at("/operating_policy/id").asText());

        CapabilitiesInput capabilities =
                new CapabilitiesInput(null, null, null);
        CreateParams inline = CreateParams.builder()
                .name("Child")
                .operatingPolicy(Selection.inline(capabilities))
                .build();
        JsonNode inlineJson = mapper.valueToTree(inline);
        assertTrue(inlineJson.at("/operating_policy/capabilities").isObject());
    }
}
