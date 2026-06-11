package com.chatbot.util;

import com.chatbot.model.Sentiment;

import java.util.List;

/**
 * Keyword-based sentiment detection (no external AI).
 */
public final class SentimentAnalyzer {

    private static final List<String> POSITIVE = List.of(
            "good", "great", "awesome", "love", "happy", "thanks", "thank you",
            "excellent", "wonderful", "amazing", "fantastic", "nice", "cool", "best");

    private static final List<String> NEGATIVE = List.of(
            "bad", "hate", "sad", "angry", "terrible", "awful", "worst", "horrible",
            "disappointed", "frustrated", "annoyed", "upset", "poor", "useless");

    private SentimentAnalyzer() {}

    public static Sentiment analyze(String input) {
        if (input == null || input.isBlank()) return Sentiment.NEUTRAL;
        String lower = input.toLowerCase();
        int pos = countMatches(lower, POSITIVE);
        int neg = countMatches(lower, NEGATIVE);
        if (pos > neg) return Sentiment.POSITIVE;
        if (neg > pos) return Sentiment.NEGATIVE;
        return Sentiment.NEUTRAL;
    }

    private static int countMatches(String text, List<String> keywords) {
        int count = 0;
        for (String word : keywords) {
            if (text.contains(word)) count++;
        }
        return count;
    }
}
