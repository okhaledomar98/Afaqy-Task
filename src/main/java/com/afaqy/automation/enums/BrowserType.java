package com.afaqy.automation.enums;

/**
 * Supported browser types for WebDriver initialisation.
 */
public enum BrowserType {
    CHROME, FIREFOX, EDGE;

    public static BrowserType fromString(String name) {
        return switch (name.toLowerCase().trim()) {
            case "firefox" -> FIREFOX;
            case "edge"    -> EDGE;
            default        -> CHROME;
        };
    }
}
