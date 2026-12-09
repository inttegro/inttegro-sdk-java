package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = ProductOrderLineItem.class, name = "product"),
        @JsonSubTypes.Type(value = FeeOrderLineItem.class, name = "fee"),
        @JsonSubTypes.Type(value = ShippingOrderLineItem.class, name = "shipping")
})
public abstract class OrderLineItem {
    public String id;
}
