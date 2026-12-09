package com.inttegro.consumer;

import com.inttegro.Client;
import com.inttegro.bankaccounts.BankAccount;
import com.inttegro.chimes.BroadcastDetail;
import com.inttegro.customers.BillingDetails;
import com.inttegro.orders.Order;
import com.inttegro.orders.Page;
import com.inttegro.payments.Payment;
import com.inttegro.paymentmethods.MobileMoneyNetwork;
import com.inttegro.wallets.Wallet;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PublicApiTest {
    @Test
    void exposesClientAtTheRootAndTypesInDomainPackages() {
        Client client = new Client("sk_test_123");
        BillingDetails billingDetails = BillingDetails.builder()
                .name("Akua Mensah")
                .email("akua@example.com")
                .build();
        Wallet wallet = Wallet.builder()
                .type(com.inttegro.wallets.Type.MOBILE_MONEY)
                .build();
        BankAccount bankAccount = BankAccount.builder()
                .type(com.inttegro.bankaccounts.Type.GHANA_BANK_ACCOUNT)
                .build();

        assertNotNull(client.orders());
        assertEquals("Akua Mensah", billingDetails.name);
        assertEquals(com.inttegro.wallets.Type.MOBILE_MONEY, wallet.type);
        assertEquals(com.inttegro.bankaccounts.Type.GHANA_BANK_ACCOUNT, bankAccount.type);
        assertEquals("com.inttegro", Client.class.getPackageName());
        assertEquals("com.inttegro.orders", Order.class.getPackageName());
        assertEquals("com.inttegro.orders", Page.class.getPackageName());
        assertEquals("com.inttegro.customers", BillingDetails.class.getPackageName());
        assertEquals("com.inttegro.payments", Payment.class.getPackageName());
        assertEquals("com.inttegro.chimes", BroadcastDetail.class.getPackageName());
        assertEquals("com.inttegro.paymentmethods", MobileMoneyNetwork.class.getPackageName());
        assertEquals("com.inttegro.wallets", Wallet.class.getPackageName());
        assertEquals("com.inttegro.bankaccounts", BankAccount.class.getPackageName());
    }
}
