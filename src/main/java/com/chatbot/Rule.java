package com.chatbot;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Encapsulates a single chatbot rule with regex pattern, response, and priority.
 */
public class Rule implements Comparable<Rule> {

    private final int priority;
    private final Pattern pattern;
    private final String response;
    private final String category;

    public Rule(int priority, String regex, String response, String category) {
        this.priority = priority;
        this.pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        this.response = Objects.requireNonNull(response);
        this.category = category != null ? category : "general";
    }

    public boolean matches(String input) {
        return input != null && pattern.matcher(input.trim()).find();
    }

    public int getPriority() { return priority; }
    public Pattern getPattern() { return pattern; }
    public String getResponse() { return response; }
    public String getCategory() { return category; }

    @Override
    public int compareTo(Rule other) {
        return Integer.compare(other.priority, this.priority);
    }

    @Override
    public String toString() {
        return String.format("Rule[priority=%d, category=%s, pattern=%s]",
                priority, category, pattern.pattern());
    }
}
