package com.inttegro.prices;

import com.inttegro.money.Currency;

/** An inline price supplied in a request. Its amount fields are embedded on the wire. */
public class Params {
    public Currency currency;
    public Long value;

    public static Params of(Currency currency, long value) {
        return builder().currency(currency).value(value).build();
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Params price = new Params();
        public Builder currency(Currency currency) { price.currency = currency; return this; }
        public Builder value(long value) { price.value = value; return this; }
        public Params build() { return price; }
    }
}
