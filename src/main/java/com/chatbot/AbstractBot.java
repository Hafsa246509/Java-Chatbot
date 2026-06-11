package com.chatbot;

import com.chatbot.model.ConversationStats;
import com.chatbot.model.Sentiment;

/**
 * Abstract base class providing shared bot behavior.
 * Demonstrates abstraction and inheritance.
 */
public abstract class AbstractBot {

    protected final ChatHistory chatHistory;
    protected final User user;
    protected final ConversationStats stats;
    protected final ResponseGenerator responseGenerator;

    protected AbstractBot(User user, ResponseGenerator responseGenerator) {
        this.user = user;
        this.responseGenerator = responseGenerator;
        this.chatHistory = new ChatHistory();
        this.stats = new ConversationStats();
    }

    public abstract String processInput(String input);

    public abstract String getBotName();

    protected String handleNameRecognition(String input) {
        if (user.tryRecognizeName(input)) {
            return responseGenerator.personalize(
                    "Nice to meet you, {name}! I'll remember your name.", user);
        }
        return null;
    }

    protected void recordExchange(String userInput, String botResponse, Sentiment sentiment) {
        chatHistory.addUserMessage(userInput, user.getDisplayName());
        stats.recordUserMessage(sentiment);
        chatHistory.addBotMessage(botResponse, getBotName());
        stats.recordBotMessage();
    }

    public ChatHistory getChatHistory() { return chatHistory; }
    public User getUser() { return user; }
    public ConversationStats getStats() { return stats; }
    public ResponseGenerator getResponseGenerator() { return responseGenerator; }

    public void resetConversation() {
        chatHistory.clear();
        stats.reset();
    }
}
