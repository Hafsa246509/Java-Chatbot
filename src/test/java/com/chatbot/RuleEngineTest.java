package com.chatbot;

import com.chatbot.exception.RuleLoadException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RuleEngineTest {

    private RuleEngine ruleEngine;

    @BeforeEach
    void setUp() throws RuleLoadException {
        ruleEngine = new RuleEngine();
        String rules = "100|(?i)^help$|Help text|help\n"
                + "90|(?i)^hello$|Hello there|greeting\n";
        ruleEngine.loadRulesFromStream(
                new ByteArrayInputStream(rules.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void loadsRulesSuccessfully() {
        assertEquals(2, ruleEngine.getRuleCount());
    }

    @Test
    void matchesHigherPriorityRuleFirst() {
        Optional<Rule> rule = ruleEngine.findMatchingRule("help");
        assertTrue(rule.isPresent());
        assertEquals("help", rule.get().getCategory());
    }

    @Test
    void matchesGreetingPattern() {
        Optional<Rule> rule = ruleEngine.findMatchingRule("Hello");
        assertTrue(rule.isPresent());
        assertEquals("Hello there", rule.get().getResponse());
    }

    @Test
    void returnsEmptyForNoMatch() {
        Optional<Rule> rule = ruleEngine.findMatchingRule("xyz unknown query");
        assertTrue(rule.isEmpty());
    }
}
