package com.chatbot;

import com.chatbot.exception.RuleLoadException;
import com.chatbot.gui.ChatFrame;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.nio.file.Path;

/**
 * Application entry point. Bootstraps the chatbot and launches the GUI.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                configureLookAndFeel();
                ChatBot chatBot = createChatBot();
                FileManager fileManager = new FileManager(java.nio.file.Paths.get("conversations"));
                ChatFrame frame = new ChatFrame(chatBot, fileManager);
                frame.setVisible(true);
            } catch (RuleLoadException e) {
                System.err.println("Failed to load chatbot rules: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Failed to load chatbot rules:\n" + e.getMessage(),
                        "Startup Error", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            } catch (Exception e) {
                System.err.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Unexpected error:\n" + e.getMessage(),
                        "Startup Error", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }

    private static void configureLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to default L&F
        }
    }

    private static ChatBot createChatBot() throws RuleLoadException {
        User user = new User("Guest");
        ResponseGenerator responseGenerator = new ResponseGenerator();
        RuleEngine ruleEngine = new RuleEngine();
        ruleEngine.loadRulesFromResource("rules.txt");
        return new ChatBot(user, ruleEngine, responseGenerator);
    }
}
