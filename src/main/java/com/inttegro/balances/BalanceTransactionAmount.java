package com.inttegro.balances;

import com.inttegro.money.Currency;

/**
 * Amount carried by a balance transaction. Payment transactions populate the
 * available, pending, and spent partition; refund and payout amounts omit it.
 */
public class BalanceTransactionAmount {
    public Currency currency;
    public long value;
    public Long available;
    public Long pending;
    public Long spent;
}
