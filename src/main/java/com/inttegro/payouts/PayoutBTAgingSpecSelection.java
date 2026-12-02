package com.inttegro.payouts;

/** Selects one canonical balance-transaction aging rule. */
public final class PayoutBTAgingSpecSelection {
    /** Stable public identifier for the rule to apply. */
    public PayoutBTAgingSpecId id;
    public PayoutBTAgingSpecSelection() {}
    public PayoutBTAgingSpecSelection(PayoutBTAgingSpecId id) { this.id = id; }
}
