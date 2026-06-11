package com.chatbot.exception;

/**
 * Base exception for all chatbot-related errors.
 * Demonstrates custom exception handling hierarchy.
 */
public class ChatBotException extends Exception {

    public ChatBotException(String message) {
        super(message);
    }

    public ChatBotException(String message, Throwable cause) {
        super(message, cause);
    }
}
