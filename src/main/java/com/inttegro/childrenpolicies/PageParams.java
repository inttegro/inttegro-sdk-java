package com.inttegro.childrenpolicies;

/** Optional pagination parameters for listing children-policy versions. */
public final class PageParams {
    public Integer number;
    public Integer size;

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private final PageParams params = new PageParams();

        public Builder number(Integer number) { params.number = number; return this; }
        public Builder size(Integer size) { params.size = size; return this; }
        public PageParams build() { return params; }
    }
}
