package com.inttegro.files;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class PageParams {
    @JsonProperty("created_after")
    public OffsetDateTime createdAfter;
    @JsonProperty("created_before")
    public OffsetDateTime createdBefore;
    @JsonProperty("page_number")
    public Integer pageNumber;
    @JsonProperty("page_size")
    public Integer pageSize;
    public String purpose;
    public Status status;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final PageParams params = new PageParams();
        public Builder createdAfter(OffsetDateTime createdAfter) { params.createdAfter = createdAfter; return this; }
        public Builder createdBefore(OffsetDateTime createdBefore) { params.createdBefore = createdBefore; return this; }
        public Builder pageNumber(Integer pageNumber) { params.pageNumber = pageNumber; return this; }
        public Builder pageSize(Integer pageSize) { params.pageSize = pageSize; return this; }
        public Builder purpose(String purpose) { params.purpose = purpose; return this; }
        public Builder status(Status status) { params.status = status; return this; }
        public PageParams build() { return params; }
    }
}
