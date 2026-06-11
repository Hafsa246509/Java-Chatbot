package com.chatbot;

import com.chatbot.model.Sentiment;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.Random;

/**
 * Generates personalized responses with sentiment-aware modifications.
 */
public class ResponseGenerator {

    private final Properties personality = new Properties();
    private final Random random = new Random();

    public ResponseGenerator() {
        loadPersonality("personality.properties");
    }

    public void loadPersonality(String resourcePath) {
        try (InputStream stream = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (stream != null) {
                personality.load(stream);
            }
        } catch (IOException ignored) {
            personality.setProperty("bot.name", "Nova");
            personality.setProperty("bot.tone", "friendly");
        }
    }

    public String personalize(String template, User user) {
        LocalDateTime now = LocalDateTime.now();
        String result = template
                .replace("{name}", user.getDisplayName())
                .replace("{botName}", getBotName())
                .replace("{time}", now.format(DateTimeFormatter.ofPattern("HH:mm:ss")))
                .replace("{date}", now.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy")));
        return applyTone(result);
    }

    public String applySentiment(String response, Sentiment sentiment) {
        switch (sentiment) {
            case POSITIVE:
                return response + " " + pickRandom(
                        "I'm glad you're feeling positive!",
                        "That's wonderful to hear!",
                        "Your enthusiasm is contagious!");
            case NEGATIVE:
                return response + " " + pickRandom(
                        "I'm sorry you're feeling that way. I'm here to help.",
                        "Let me know if there's anything I can do to assist.",
                        "I hope things get better soon.");
            default:
                return response;
        }
    }

    public String getWelcomeMessage(User user) {
        return personalize(
                "Hello {name}! I'm {botName}, your rule-based assistant. "
                        + "Type 'help' to see what I can do.", user);
    }

    public String getUnknownResponse() {
        return pickRandom(
                "I'm not sure I understand. Try typing 'help' for available commands.",
                "Hmm, I don't have a rule for that. Could you rephrase?",
                "That's new to me! Type 'help' to see what I know.");
    }

    public String getBotName() {
        return personality.getProperty("bot.name", "Nova");
    }

    public String getTone() {
        return personality.getProperty("bot.tone", "friendly");
    }

    private String applyTone(String text) {
        String tone = getTone();
        if ("professional".equalsIgnoreCase(tone)) {
            return text;
        }
        return text;
    }

    private String pickRandom(String... options) {
        return options[random.nextInt(options.length)];
    }
}
