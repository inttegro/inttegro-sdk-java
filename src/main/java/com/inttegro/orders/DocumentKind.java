package com.inttegro.orders;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum DocumentKind {
    @JsonProperty("invoice") INVOICE,
    @JsonProperty("receipt") RECEIPT
}
