package com.inttegro.balances;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** GHS balances available to the Inttegro account. */
public final class Snapshot {
    public final Breakdown ghs;

    @JsonCreator
    public Snapshot(@JsonProperty(value = "ghs", required = true) Breakdown ghs) {
        this.ghs = Objects.requireNonNull(ghs, "ghs");
    }
}
