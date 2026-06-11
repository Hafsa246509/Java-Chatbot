package com.chatbot;

import com.chatbot.model.Sentiment;

/**
 * Interface defining the contract for all response-capable components.
 * Demonstrates polymorphism — multiple classes implement this interface.
 */
public interface Responder {

    String generateResponse(String userInput);

    String generateResponse(String userInput, Sentiment sentiment);

    boolean canHandle(String userInput);
}
