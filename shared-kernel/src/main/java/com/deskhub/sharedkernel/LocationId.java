package com.deskhub.sharedkernel;

import java.util.Objects;
import java.util.UUID;

public record LocationId(UUID value) {

    public LocationId {
        Objects.requireNonNull(value);
    }

    public static LocationId generate() {
        return new LocationId(UUID.randomUUID());
    }
}