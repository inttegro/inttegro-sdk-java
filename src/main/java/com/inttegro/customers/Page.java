package com.inttegro.customers;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class Page {
    public Integer number;
    public Integer size;
    public Customer[] customers;
}
