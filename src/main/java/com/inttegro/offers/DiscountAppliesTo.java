package com.inttegro.offers;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class DiscountAppliesTo {
    public String type;
    @JsonProperty("line_item_type") public TypeSelector lineItemType;
    @JsonProperty("product_type") public TypeSelector productType;
    public IdSelector product;
    public IdSelector bundle;

    public static class TypeSelector {
        public String type;
    }

    public static class IdSelector {
        public List<String> ids;
    }
}
