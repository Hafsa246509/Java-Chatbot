package com.chatbot;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Represents the chat user with encapsulated state and name-recognition logic.
 */
public class User {

    private static final Pattern NAME_PATTERNS = Pattern.compile(
            "(?i)(?:my name is|i am|i'm|call me)\\s+([A-Za-z][A-Za-z0-9_-]{1,20})");

    private String name;
    private final String defaultName;

    public User(String defaultName) {
        this.defaultName = defaultName != null ? defaultName : "Guest";
        this.name = this.defaultName;
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = capitalize(name.trim());
        }
    }

    public boolean tryRecognizeName(String input) {
        if (input == null) return false;
        Matcher matcher = NAME_PATTERNS.matcher(input);
        if (matcher.find()) {
            setName(matcher.group(1));
            return true;
        }
        return false;
    }

    public String getDisplayName() {
        return name.equals(defaultName) ? defaultName : name;
    }

    public boolean hasCustomName() {
        return !name.equals(defaultName);
    }

    private String capitalize(String value) {
        if (value.length() == 1) return value.toUpperCase();
        return Character.toUpperCase(value.charAt(0)) + value.substring(1).toLowerCase();
    }
}
