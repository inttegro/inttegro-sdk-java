package com.inttegro.customers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Available customer balances keyed by lowercase currency code. */
public final class Balance {
    private final Map<String, BalanceValue> values;

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public Balance(Map<String, BalanceValue> values) {
        this.values = values == null ? Map.of() : new LinkedHashMap<>(values);
    }

    public BalanceValue get(String currency) { return values.get(currency); }
    public int size() { return values.size(); }

    @JsonValue
    public Map<String, BalanceValue> values() {
        return Collections.unmodifiableMap(values);
    }
}
