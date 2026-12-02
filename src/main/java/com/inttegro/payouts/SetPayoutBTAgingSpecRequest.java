package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Request for changing payout balance-transaction aging. */
public final class SetPayoutBTAgingSpecRequest {
    /** Rule to use for future payout eligibility checks. */
    @JsonProperty("bt_aging_spec") public PayoutBTAgingSpecSelection btAgingSpec;
    public SetPayoutBTAgingSpecRequest() {}
    public SetPayoutBTAgingSpecRequest(PayoutBTAgingSpecSelection btAgingSpec) { this.btAgingSpec = btAgingSpec; }
}
