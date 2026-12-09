package com.inttegro.payouts;

/** Selects one canonical balance-transaction aging rule. */
public final class BTAgingSpecSelection {
    /** Stable public identifier for the rule to apply. */
    public BTAgingSpecId id;
    public BTAgingSpecSelection() {}
    public BTAgingSpecSelection(BTAgingSpecId id) { this.id = id; }
}
