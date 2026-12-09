package com.inttegro.prices;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Page {
    public Integer number;
    public Integer size;
    public java.util.List<CatalogPrice> prices;
}
