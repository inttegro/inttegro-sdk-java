package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Request for changing payout balance-transaction aging. */
public final class SetBTAgingSpecRequest {
    /** Rule to use for future payout eligibility checks. */
    @JsonProperty("bt_aging_spec") public BTAgingSpecSelection btAgingSpec;
    public SetBTAgingSpecRequest() {}
    public SetBTAgingSpecRequest(BTAgingSpecSelection btAgingSpec) { this.btAgingSpec = btAgingSpec; }
}
