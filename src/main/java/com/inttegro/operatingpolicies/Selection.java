package com.inttegro.operatingpolicies;

public sealed interface Selection permits Selection.ById, Selection.Inline {
    record ById(String id) implements Selection {}
    record Inline(CapabilitiesInput capabilities) implements Selection {}

    static ById byId(String id) { return new ById(id); }
    static Inline inline(CapabilitiesInput capabilities) { return new Inline(capabilities); }
}
