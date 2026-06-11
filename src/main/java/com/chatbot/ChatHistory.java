package com.chatbot;

import com.chatbot.model.MessageType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages conversation history using composition (contains Message objects).
 */
public class ChatHistory {

    private final List<Message> messages = new ArrayList<>();

    public void addMessage(Message message) {
        messages.add(message);
    }

    public void addUserMessage(String content, String senderName) {
        addMessage(new Message(content, MessageType.USER, senderName));
    }

    public void addBotMessage(String content, String botName) {
        addMessage(new Message(content, MessageType.BOT, botName));
    }

    public void addSystemMessage(String content) {
        addMessage(new Message(content, MessageType.SYSTEM, "System"));
    }

    public List<Message> getMessages() {
        return Collections.unmodifiableList(messages);
    }

    public Message getLastMessage() {
        return messages.isEmpty() ? null : messages.get(messages.size() - 1);
    }

    public int size() {
        return messages.size();
    }

    public void clear() {
        messages.clear();
    }

    public List<String> toExportLines() {
        List<String> lines = new ArrayList<>();
        for (Message msg : messages) {
            lines.add(msg.toFileFormat());
        }
        return lines;
    }
}
