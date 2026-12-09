package com.inttegro.orders;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.paymentmethods.MobileMoneyNetwork;
import com.inttegro.customers.BillingDetails;
import com.inttegro.customers.Data;
import com.inttegro.customers.Shipping;
import com.inttegro.paymentmethods.PaymentMethod;
import com.inttegro.refunds.Refund;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class PayoutMobileMoney {
    @JsonProperty("account_number")
    public String accountNumber;
    public MobileMoneyNetwork network;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final PayoutMobileMoney mobileMoney = new PayoutMobileMoney();
        public Builder accountNumber(String accountNumber) { mobileMoney.accountNumber = accountNumber; return this; }
        public Builder network(MobileMoneyNetwork network) { mobileMoney.network = network; return this; }
        public PayoutMobileMoney build() { return mobileMoney; }
    }
}
