package com.inttegro.purchaseintents;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.CustomData;
import com.inttegro.products.Attribute;
import com.inttegro.products.Dimensions;
import com.inttegro.products.Media;
import com.inttegro.products.PriceSummary;
import com.inttegro.products.Shipment;
import com.inttegro.products.Type;
import java.util.List;

public class Product {
    public String id;
    public String about;
    public boolean active;
    @JsonProperty("archived_at")
    public OffsetDateTime archivedAt;
    public List<Attribute> attributes;
    public String category;
    @JsonProperty("created_at")
    public OffsetDateTime createdAt;
    @JsonProperty("custom_data")
    public CustomData customData;
    public String description;
    public Dimensions dimensions;
    public Media media;
    public String name;
    public List<PriceSummary> prices;
    @JsonProperty("published_at")
    public OffsetDateTime publishedAt;
    public String reference;
    public Shipment shipment;
    @JsonProperty("tax_code")
    public String taxCode;
    public Type type;
    @JsonProperty("unit_dim")
    public String unitDim;
    @JsonProperty("updated_at")
    public OffsetDateTime updatedAt;
    @JsonProperty("variant_set_id")
    public String variantSetId;
}
