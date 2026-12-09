package com.deskhub.config;

import org.testcontainers.postgresql.PostgreSQLContainer;

public final class PostgresTestContainer {

    private static PostgreSQLContainer instance;

    private PostgresTestContainer() {
    }

    public static PostgreSQLContainer getInstance() {
        if (instance == null) {
            instance = new PostgreSQLContainer("postgres:15");
            instance.start();
        }

        return instance;
    }
}
