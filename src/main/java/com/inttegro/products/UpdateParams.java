package com.inttegro.products;

import com.inttegro.CustomData;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class UpdateParams {
    @JsonProperty("product_id")
    public String productId;
    public Type type;
    public String reference;
    public String name;
    public String description;
    public String about;
    @JsonProperty("tax_code")
    public String taxCode;
    public String category;
    public Shipment shipment;
    public Dimensions dimensions;
    @JsonProperty("unit_dimension") public String unitDimension;
    public Media media;
    public List<Attribute> attributes;
    @JsonProperty("custom_data")
    public CustomData customData;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final UpdateParams params = new UpdateParams();
        public Builder productId(String productId) { params.productId = productId; return this; }
        public Builder type(Type type) { params.type = type; return this; }
        public Builder reference(String reference) { params.reference = reference; return this; }
        public Builder name(String name) { params.name = name; return this; }
        public Builder description(String description) { params.description = description; return this; }
        public Builder about(String about) { params.about = about; return this; }
        public Builder taxCode(String taxCode) { params.taxCode = taxCode; return this; }
        public Builder category(String category) { params.category = category; return this; }
        public Builder shipment(Shipment shipment) { params.shipment = shipment; return this; }
        public Builder dimensions(Dimensions dimensions) { params.dimensions = dimensions; return this; }
        public Builder unitDimension(String unitDimension) { params.unitDimension = unitDimension; return this; }
        public Builder media(Media media) { params.media = media; return this; }
        public Builder attributes(List<Attribute> attributes) { params.attributes = attributes; return this; }
        public Builder customData(CustomData customData) { params.customData = customData; return this; }
        public UpdateParams build() { return params; }
    }
}
