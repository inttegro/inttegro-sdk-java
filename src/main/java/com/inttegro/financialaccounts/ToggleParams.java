package com.inttegro.financialaccounts;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class ToggleParams {
    @JsonProperty("account_id") public String accountId;
    @JsonProperty("unset_as_payout_destination") public Boolean unsetAsPayoutDestination;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final ToggleParams params = new ToggleParams();
        public Builder accountId(String accountId) { params.accountId = accountId; return this; }
        public Builder unsetAsPayoutDestination(Boolean unsetAsPayoutDestination) { params.unsetAsPayoutDestination = unsetAsPayoutDestination; return this; }
        public Builder unsetAsPayoutDestination(boolean unsetAsPayoutDestination) { params.unsetAsPayoutDestination = unsetAsPayoutDestination; return this; }
        public ToggleParams build() { return params; }
    }
}
