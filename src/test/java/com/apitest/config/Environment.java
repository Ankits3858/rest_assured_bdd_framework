package com.apitest.config;

public enum Environment {
    STAGING("staging"),
    PRODUCTION("production"),
    DEV("dev");

    private final String value;

    Environment(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Environment fromString(String env) {
        for (Environment environment : Environment.values()) {
            if (environment.value.equalsIgnoreCase(env)) {
                return environment;
            }
        }
        return STAGING; // Default
    }
}
