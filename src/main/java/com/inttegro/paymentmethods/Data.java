package com.inttegro.paymentmethods;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class Data {
    public Type type;
    @JsonProperty("mobile_money")
    public MobileMoneyParams mobileMoney;

    public static Builder builder() { return new Builder(); }

    public static Data mobileMoney(java.util.function.Consumer<MobileMoneyParams.Builder> fn) {
        MobileMoneyParams.Builder b = new MobileMoneyParams.Builder();
        fn.accept(b);
        Data data = new Data();
        data.type = Type.MOBILE_MONEY;
        data.mobileMoney = b.build();
        return data;
    }

    public static class Builder {
        private final Data data = new Data();
        public Builder type(Type type) { data.type = type; return this; }
        public Builder mobileMoney(MobileMoneyParams mobileMoney) { data.mobileMoney = mobileMoney; return this; }
        public Data build() { return data; }
    }
}
