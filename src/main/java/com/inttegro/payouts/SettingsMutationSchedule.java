package com.inttegro.payouts;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Updated payout schedule returned after a settings mutation. */
public final class SettingsMutationSchedule {
    public String description;
    public String id;
    public String interval;
    public String name;
    @JsonProperty("schedule_on") public String scheduleOn;
    public SettingsMutationScheduleSpec spec;
    public String type;
}
