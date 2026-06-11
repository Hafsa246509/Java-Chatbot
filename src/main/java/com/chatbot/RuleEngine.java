package com.chatbot;

import com.chatbot.exception.RuleLoadException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Loads and evaluates rules with priority-based regex pattern matching.
 */
public class RuleEngine {

    private final List<Rule> rules = new ArrayList<>();

    public void loadRulesFromResource(String resourcePath) throws RuleLoadException {
        InputStream stream = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (stream == null) {
            throw new RuleLoadException("Rules file not found: " + resourcePath);
        }
        loadRulesFromStream(stream);
    }

    public void loadRulesFromStream(InputStream stream) throws RuleLoadException {
        rules.clear();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                parseRuleLine(line, lineNumber);
            }
        } catch (IOException e) {
            throw new RuleLoadException("Failed to read rules file", e);
        }
        Collections.sort(rules);
    }

    private void parseRuleLine(String line, int lineNumber) throws RuleLoadException {
        // Format: priority|pattern|response|category
        // Regex patterns can contain |, so we need to find the pattern end by counting parentheses
        int firstPipe = line.indexOf('|');
        
        if (firstPipe == -1) {
            throw new RuleLoadException("Invalid rule at line " + lineNumber + ": " + line);
        }
        
        try {
            int priority = Integer.parseInt(line.substring(0, firstPipe).trim());
            
            // Find the end of the regex pattern by counting parentheses
            String afterPriority = line.substring(firstPipe + 1);
            int patternEnd = findPatternEndByParentheses(afterPriority);
            
            if (patternEnd == -1) {
                throw new RuleLoadException("Invalid rule at line " + lineNumber + ": " + line);
            }
            
            String pattern = afterPriority.substring(0, patternEnd).trim();
            String remaining = afterPriority.substring(patternEnd + 1);
            
            // Now split response and category from remaining
            int lastPipe = remaining.lastIndexOf('|');
            String response, category;
            
            if (lastPipe == -1) {
                response = remaining.trim();
                category = "general";
            } else {
                response = remaining.substring(0, lastPipe).trim();
                category = remaining.substring(lastPipe + 1).trim();
            }
            
            rules.add(new Rule(priority, pattern, response, category));
        } catch (NumberFormatException e) {
            throw new RuleLoadException("Invalid priority at line " + lineNumber, e);
        }
    }
    
    private int findPatternEndByParentheses(String str) {
        // Count parentheses to find where the pattern ends
        int depth = 0;
        boolean inPattern = false;
        
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            
            if (c == '(') {
                depth++;
                inPattern = true;
            } else if (c == ')') {
                depth--;
                if (depth == 0 && inPattern) {
                    // Check if next char is | (pattern end)
                    if (i + 1 < str.length() && str.charAt(i + 1) == '|') {
                        return i + 1;
                    }
                }
            } else if (c == '|' && depth == 0 && inPattern) {
                // Found a pipe at depth 0, this is the pattern end
                return i;
            }
        }
        
        // If no clear pattern end found, look for last pipe before response
        // This is a fallback for patterns without parentheses
        int firstPipe = str.indexOf('|');
        if (firstPipe != -1) {
            return firstPipe;
        }
        
        return -1;
    }

    public Optional<Rule> findMatchingRule(String input) {
        for (Rule rule : rules) {
            if (rule.matches(input)) {
                return Optional.of(rule);
            }
        }
        return Optional.empty();
    }

    public List<Rule> getRules() {
        return Collections.unmodifiableList(rules);
    }

    public int getRuleCount() {
        return rules.size();
    }
}
