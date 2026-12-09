package com.inttegro.keys;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class PageParams {
    public Integer page;
    public Integer number;
    public Integer size;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final PageParams params = new PageParams();
        public Builder page(Integer page) { params.page = page; return this; }
        public Builder number(Integer number) { params.number = number; return this; }
        public Builder size(Integer size) { params.size = size; return this; }
        public PageParams build() { return params; }
    }
}
