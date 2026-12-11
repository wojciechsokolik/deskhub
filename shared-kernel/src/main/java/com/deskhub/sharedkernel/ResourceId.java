package com.deskhub.sharedkernel;

import java.util.Objects;
import java.util.UUID;

public record ResourceId(UUID value) {

    public ResourceId {
        Objects.requireNonNull(value);
    }

    public static ResourceId generate() {
        return new ResourceId(UUID.randomUUID());
    }
}
