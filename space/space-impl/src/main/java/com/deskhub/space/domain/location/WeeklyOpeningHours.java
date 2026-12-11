package com.deskhub.space.domain.location;

import java.time.DayOfWeek;
import java.util.Map;
import java.util.Optional;

public record WeeklyOpeningHours(
        Map<DayOfWeek, OpeningHours> schedule
) {

    public WeeklyOpeningHours {
        schedule = Map.copyOf(schedule);
    }

    public Optional<OpeningHours> forDay(DayOfWeek day) {
        return Optional.ofNullable(schedule.get(day));
    }
}
