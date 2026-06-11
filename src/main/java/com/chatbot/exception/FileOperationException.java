package com.chatbot.exception;

public class FileOperationException extends ChatBotException {
    public FileOperationException(String message) { super(message); }
    public FileOperationException(String message, Throwable cause) { super(message, cause); }
}
