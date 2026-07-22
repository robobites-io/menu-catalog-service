package io.robobites.catalog.domain;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

public class AvailabilityWindow {
    private Set<DayOfWeek> days;
    private LocalTime startTime;
    private LocalTime endTime;

    public Set<DayOfWeek> getDays() {
        return days;
    }

    public void setDays(Set<DayOfWeek> days) {
        this.days = days;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}
