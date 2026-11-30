package com.inttegro.payouts;

/** Selects a balance-transaction aging rule by stable ID. */
public final class PayoutBTAgingSpecSelection {
    public PayoutBTAgingSpecId id;
    public PayoutBTAgingSpecSelection() {}
    public PayoutBTAgingSpecSelection(PayoutBTAgingSpecId id) { this.id = id; }
}
