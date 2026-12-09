package com.inttegro.paymentmethods;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class Settings {
    @JsonProperty("mobile_money")
    public TypeSetting mobileMoney;
    @JsonProperty("bank_account")
    public TypeSetting bankAccount;
    public TypeSetting card;
    public TypeSetting motito;
}
