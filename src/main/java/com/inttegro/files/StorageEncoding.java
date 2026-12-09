package com.inttegro.files;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum StorageEncoding {
    @JsonProperty("identity") IDENTITY,
    @JsonProperty("br") BROTLI
}
