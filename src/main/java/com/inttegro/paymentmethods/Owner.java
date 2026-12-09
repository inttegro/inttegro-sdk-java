package com.inttegro.paymentmethods;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class Owner {
    public String name;
    public OwnerAddress address;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Owner owner = new Owner();
        public Builder name(String name) { owner.name = name; return this; }
        public Builder address(OwnerAddress address) { owner.address = address; return this; }
        public Owner build() { return owner; }
    }
}
