package com.inttegro.balances;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BalanceTransactionPageParams {
    @JsonProperty("page_number") public Integer pageNumber;
    @JsonProperty("page_size") public Integer pageSize;

    public static Builder builder() { return new Builder(); }

    public BalanceTransactionPageParams withDefaults() {
        BalanceTransactionPageParams normalized = new BalanceTransactionPageParams();
        // The API requires both keys. A non-null zero page number is preserved
        // because it requests an empty page.
        normalized.pageNumber = pageNumber == null ? 1 : pageNumber;
        normalized.pageSize = pageSize == null ? 20 : pageSize;
        return normalized;
    }

    public static class Builder {
        private final BalanceTransactionPageParams params = new BalanceTransactionPageParams();
        public Builder pageNumber(Integer pageNumber) { params.pageNumber = pageNumber; return this; }
        public Builder pageSize(Integer pageSize) { params.pageSize = pageSize; return this; }
        public BalanceTransactionPageParams build() { return params.withDefaults(); }
    }
}
