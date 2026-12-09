package com.inttegro.wallets;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Wallet {
    public Type type;
    @JsonProperty("mobile_money") public MobileMoney mobileMoney;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Wallet wallet = new Wallet();
        public Builder type(Type type) { wallet.type = type; return this; }
        public Builder mobileMoney(MobileMoney mobileMoney) { wallet.mobileMoney = mobileMoney; return this; }
        public Wallet build() { return wallet; }
    }
}
