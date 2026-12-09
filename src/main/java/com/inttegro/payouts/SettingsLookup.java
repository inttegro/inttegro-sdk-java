package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Complete payout settings returned by the settings endpoint. */
public final class SettingsLookup {
    public Destinations destinations;
    @JsonProperty("fx_enabled") public Boolean fxEnabled;
    public SettingsLimits limits;
    public SettingsLookupSchedule schedule;
}
