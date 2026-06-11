package com.chatbot.model;

public class ConversationStats {
    private int totalMessages, userMessages, botMessages;
    private int positiveCount, negativeCount, neutralCount, unknownResponses;

    public void recordUserMessage(Sentiment s) {
        totalMessages++; userMessages++;
        switch (s) {
            case POSITIVE:
                positiveCount++;
                break;
            case NEGATIVE:
                negativeCount++;
                break;
            default:
                neutralCount++;
                break;
        }
    }

    public void recordBotMessage() { totalMessages++; botMessages++; }
    public void recordUnknownResponse() { unknownResponses++; }

    public int getTotalMessages() { return totalMessages; }
    public int getUserMessages() { return userMessages; }
    public int getBotMessages() { return botMessages; }
    public int getUnknownResponses() { return unknownResponses; }

    public void reset() {
        totalMessages = userMessages = botMessages = 0;
        positiveCount = negativeCount = neutralCount = unknownResponses = 0;
    }

    public String getSummary() {
        return String.format("Msgs: %d | User: %d | Bot: %d | +%d ~%d -%d | Unknown: %d",
                totalMessages, userMessages, botMessages,
                positiveCount, neutralCount, negativeCount, unknownResponses);
    }
}
