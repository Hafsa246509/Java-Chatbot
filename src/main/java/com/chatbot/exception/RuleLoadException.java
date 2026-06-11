package com.chatbot.exception;

/**
 * Thrown when chatbot rules cannot be loaded or parsed from configuration.
 */
public class RuleLoadException extends ChatBotException {

    public RuleLoadException(String message) {
        super(message);
    }

    public RuleLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
