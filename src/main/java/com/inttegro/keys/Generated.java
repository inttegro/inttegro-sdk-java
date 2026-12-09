package com.inttegro.keys;

import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Generated {
    public String id;
    public String label;
    @JsonProperty("token_type")
    public TokenType tokenType;
    @JsonProperty("issued_at")
    public OffsetDateTime issuedAt;
    public String token;
}
