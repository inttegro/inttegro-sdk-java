package com.inttegro.refunds;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class SettlementMobileMoneyPaymentMethod extends SettlementPaymentMethod {
    @JsonProperty("mobile_money") public SettlementMobileMoney mobileMoney;
}
