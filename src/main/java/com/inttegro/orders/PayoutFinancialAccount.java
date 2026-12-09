package com.inttegro.orders;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inttegro.bankaccounts.BankAccount;
import com.inttegro.customers.BillingDetails;
import com.inttegro.customers.Data;
import com.inttegro.customers.Shipping;
import com.inttegro.paymentmethods.PaymentMethod;
import com.inttegro.refunds.Refund;
import com.inttegro.financialaccounts.Type;
import com.inttegro.financialaccounts.DoshAccount;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class PayoutFinancialAccount {
    public Type type;
    public PayoutWallet wallet;
    @JsonProperty("bank_account") public BankAccount bankAccount;
    @JsonProperty("dosh_account") public DoshAccount doshAccount;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final PayoutFinancialAccount account = new PayoutFinancialAccount();
        public Builder type(Type type) { account.type = type; return this; }
        public Builder wallet(PayoutWallet wallet) { account.wallet = wallet; return this; }
        public Builder bankAccount(BankAccount bankAccount) { account.bankAccount = bankAccount; return this; }
        public Builder doshAccount(DoshAccount doshAccount) { account.doshAccount = doshAccount; return this; }
        public PayoutFinancialAccount build() { return account; }
    }
}
