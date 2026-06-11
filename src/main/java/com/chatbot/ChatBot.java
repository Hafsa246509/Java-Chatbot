package com.chatbot;

import com.chatbot.model.Sentiment;
import com.chatbot.util.SentimentAnalyzer;

import java.util.Optional;

/**
 * Concrete chatbot implementation extending AbstractBot and implementing Responder.
 * Demonstrates inheritance, polymorphism, and composition.
 */
public class ChatBot extends AbstractBot implements Responder {

    private final RuleEngine ruleEngine;

    public ChatBot(User user, RuleEngine ruleEngine, ResponseGenerator responseGenerator) {
        super(user, responseGenerator);
        this.ruleEngine = ruleEngine;
    }

    @Override
    public String getBotName() {
        return responseGenerator.getBotName();
    }

    @Override
    public String processInput(String input) {
        if (input == null || input.isBlank()) {
            return "Please type a message.";
        }

        String trimmed = input.trim();
        Sentiment sentiment = SentimentAnalyzer.analyze(trimmed);

        String nameResponse = handleNameRecognition(trimmed);
        if (nameResponse != null) {
            recordExchange(trimmed, nameResponse, sentiment);
            return nameResponse;
        }

        String response = generateResponse(trimmed, sentiment);
        recordExchange(trimmed, response, sentiment);
        return response;
    }

    @Override
    public String generateResponse(String userInput) {
        return generateResponse(userInput, SentimentAnalyzer.analyze(userInput));
    }

    @Override
    public String generateResponse(String userInput, Sentiment sentiment) {
        Optional<Rule> matchedRule = ruleEngine.findMatchingRule(userInput);

        String response;
        if (matchedRule.isPresent()) {
            response = responseGenerator.personalize(matchedRule.get().getResponse(), user);
        } else {
            stats.recordUnknownResponse();
            response = responseGenerator.getUnknownResponse();
        }

        return responseGenerator.applySentiment(response, sentiment);
    }

    @Override
    public boolean canHandle(String userInput) {
        return ruleEngine.findMatchingRule(userInput).isPresent()
                || user.tryRecognizeName(userInput);
    }

    public String getWelcomeMessage() {
        String welcome = responseGenerator.getWelcomeMessage(user);
        chatHistory.addBotMessage(welcome, getBotName());
        stats.recordBotMessage();
        return welcome;
    }

    public RuleEngine getRuleEngine() {
        return ruleEngine;
    }
}
