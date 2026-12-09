package com.inttegro.financialaccounts;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class LookupParams {
    @JsonProperty("account_id") public String accountId;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LookupParams params = new LookupParams();
        public Builder accountId(String accountId) { params.accountId = accountId; return this; }
        public LookupParams build() { return params; }
    }
}
