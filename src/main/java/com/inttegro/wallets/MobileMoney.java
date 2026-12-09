package com.inttegro.wallets;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.paymentmethods.MobileMoneyNetwork;

public class MobileMoney {
    public String id;
    @JsonProperty("account_number") public String accountNumber;
    public MobileMoneyNetwork network;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final MobileMoney mobileMoney = new MobileMoney();
        public Builder id(String id) { mobileMoney.id = id; return this; }
        public Builder accountNumber(String accountNumber) { mobileMoney.accountNumber = accountNumber; return this; }
        public Builder network(MobileMoneyNetwork network) { mobileMoney.network = network; return this; }
        public MobileMoney build() { return mobileMoney; }
    }
}
