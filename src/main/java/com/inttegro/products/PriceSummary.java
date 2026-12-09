package com.inttegro.products;

import com.inttegro.money.Amount;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.prices.CustomerSelectedAmount;

public class PriceSummary {
    public String id;
    public boolean active;
    public String label;
    public com.inttegro.prices.Type type;
    @JsonProperty("fixed_amount") public Amount fixedAmount;
    @JsonProperty("customer_selected_amount") public CustomerSelectedAmount customerSelectedAmount;
}
