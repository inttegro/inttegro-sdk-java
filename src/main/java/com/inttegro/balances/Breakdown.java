package com.inttegro.balances;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Breakdown {
    public Amount available;
    public Amount pending;
    public Amount reserved;
    public Amount refund;
    @JsonProperty("includes_transactions_before") public OffsetDateTime includesTransactionsBefore;
}
