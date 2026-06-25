package com.demoshop.domain.enums;

import java.util.Arrays;

public enum BrowserType {
    CHROMIUM("chromium"),
    FIREFOX("firefox"),
    WEBKIT("webkit");

    private final String value;

    BrowserType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static BrowserType fromString(String value) {
        return Arrays.stream(values())
                .filter(b -> b.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown browser: " + value + ". Supported: chromium, firefox, webkit"));
    }
}
