package com.chatbot.model;

/**
 * Represents detected user sentiment based on keyword analysis.
 */
public enum Sentiment {
    POSITIVE("positive"),
    NEGATIVE("negative"),
    NEUTRAL("neutral");

    private final String label;

    Sentiment(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
