package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Complete request for selecting payout balance-transaction aging. */
public final class SetPayoutBTAgingSpecRequest {
    @JsonProperty("bt_aging_spec") public PayoutBTAgingSpecSelection btAgingSpec;
    public SetPayoutBTAgingSpecRequest() {}
    public SetPayoutBTAgingSpecRequest(PayoutBTAgingSpecSelection btAgingSpec) { this.btAgingSpec = btAgingSpec; }
}
