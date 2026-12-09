package com.inttegro.purchaseintents;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class Variant {
    public boolean active;
    public Integer position;
    public Price price;
    public Product product;
    @JsonProperty("product_id")
    public String productId;
    @JsonProperty("variant_values")
    public Map<String, String> variantValues;
}
