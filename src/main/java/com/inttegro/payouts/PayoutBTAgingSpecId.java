package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Supported balance-transaction aging rules for payouts. */
public enum PayoutBTAgingSpecId {
    @JsonProperty("bt_aging_spec_immediate") IMMEDIATE,
    @JsonProperty("bt_aging_spec_24_hourly") HOURLY_24,
    @JsonProperty("bt_aging_spec_48_hourly") HOURLY_48,
    @JsonProperty("bt_aging_spec_168_hourly") HOURLY_168
}
