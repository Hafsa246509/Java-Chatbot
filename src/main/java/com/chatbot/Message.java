package com.chatbot;

import com.chatbot.model.MessageType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Immutable message entity with encapsulation via private fields and accessors.
 */
public class Message {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final String content;
    private final MessageType type;
    private final LocalDateTime timestamp;
    private final String senderName;

    public Message(String content, MessageType type, String senderName) {
        this.content = Objects.requireNonNull(content, "content");
        this.type = Objects.requireNonNull(type, "type");
        this.senderName = senderName != null ? senderName : "Unknown";
        this.timestamp = LocalDateTime.now();
    }

    public Message(String content, MessageType type, String senderName, LocalDateTime timestamp) {
        this.content = content;
        this.type = type;
        this.senderName = senderName != null ? senderName : "Unknown";
        this.timestamp = timestamp;
    }

    public String getContent() { return content; }
    public MessageType getType() { return type; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getSenderName() { return senderName; }

    public String getFormattedTimestamp() {
        return timestamp.format(FORMATTER);
    }

    public String toFileFormat() {
        return String.format("[%s] %s (%s): %s",
                getFormattedTimestamp(), type, senderName, content);
    }

    @Override
    public String toString() {
        return toFileFormat();
    }
}
