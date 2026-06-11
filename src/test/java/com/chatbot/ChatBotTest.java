package com.chatbot;

import com.chatbot.exception.RuleLoadException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChatBotTest {

    private ChatBot chatBot;

    @BeforeEach
    void setUp() throws RuleLoadException {
        User user = new User("Guest");
        ResponseGenerator generator = new ResponseGenerator();
        RuleEngine engine = new RuleEngine();
        engine.loadRulesFromResource("rules.txt");
        chatBot = new ChatBot(user, engine, generator);
    }

    @Test
    void respondsToGreeting() {
        String response = chatBot.processInput("hello");
        assertTrue(response.toLowerCase().contains("hello") || response.contains("Guest"));
    }

    @Test
    void recognizesUserName() {
        String response = chatBot.processInput("my name is Alice");
        assertTrue(response.contains("Alice"));
        assertEquals("Alice", chatBot.getUser().getName());
    }

    @Test
    void handlesHelpCommand() {
        String response = chatBot.processInput("help");
        assertTrue(response.toLowerCase().contains("help") || response.contains("Greetings"));
    }

    @Test
    void recordsConversationHistory() {
        chatBot.processInput("hello");
        assertTrue(chatBot.getChatHistory().size() >= 2);
    }

    @Test
    void implementsResponderInterface() {
        assertTrue(chatBot.canHandle("hello"));
        assertNotNull(chatBot.generateResponse("bye"));
    }
}
