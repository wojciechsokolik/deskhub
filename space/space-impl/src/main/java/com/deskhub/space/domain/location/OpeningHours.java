package com.deskhub.space.domain.location;

import java.time.LocalTime;
import java.util.Objects;

public record OpeningHours(
        LocalTime opensAt,
        LocalTime closesAt
) {

    public OpeningHours {
        Objects.requireNonNull(opensAt);
        Objects.requireNonNull(closesAt);

        if (!closesAt.isAfter(opensAt)) {
            throw new IllegalArgumentException(
                    "Closing time must be after opening time"
            );
        }
    }
}
