package com.chatbot.gui;

import com.chatbot.ChatBot;
import com.chatbot.FileManager;
import com.chatbot.Message;
import com.chatbot.exception.FileOperationException;
import com.chatbot.model.MessageType;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.nio.file.Path;
import java.util.List;

/**
 * Main application window with modern dark-themed chat interface.
 */
public class ChatFrame extends JFrame {

    private final ChatBot chatBot;
    private final FileManager fileManager;

    private JPanel chatPanel;
    private JScrollPane scrollPane;
    private JTextField inputField;
    private JLabel statusLabel;
    private JLabel statsLabel;
    private JLabel usernameLabel;
    private TypingIndicatorPanel typingIndicator;
    private ModernButton sendButton;

    public ChatFrame(ChatBot chatBot, FileManager fileManager) {
        this.chatBot = chatBot;
        this.fileManager = fileManager;
        initializeUI();
        showWelcomeMessage();
    }

    private void initializeUI() {
        setTitle(chatBot.getBotName() + " — Rule-Based Chatbot");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 600));
        setSize(900, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.BACKGROUND);
        setLayout(new BorderLayout(0, 0));

        // Create a panel for bottom section (input + footer)
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createChatArea(), BorderLayout.CENTER);
        bottomPanel.add(createInputPanel(), BorderLayout.CENTER);
        bottomPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ThemeManager.PANEL);
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        left.setOpaque(false);

        JPanel avatar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ThemeManager.ACCENT);
                g2.fillOval(0, 0, 40, 40);
                g2.setColor(ThemeManager.TEXT_PRIMARY);
                g2.setFont(ThemeManager.FONT_TITLE);
                String initial = chatBot.getBotName().substring(0, 1);
                g2.drawString(initial, 14, 27);
                g2.dispose();
            }
        };
        avatar.setPreferredSize(new Dimension(40, 40));
        avatar.setOpaque(false);

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        JLabel title = new JLabel(chatBot.getBotName());
        title.setFont(ThemeManager.FONT_TITLE);
        title.setForeground(ThemeManager.TEXT_PRIMARY);
        statusLabel = new JLabel("Online");
        statusLabel.setFont(ThemeManager.FONT_SMALL);
        statusLabel.setForeground(ThemeManager.SUCCESS);
        titlePanel.add(title, BorderLayout.NORTH);
        titlePanel.add(statusLabel, BorderLayout.SOUTH);

        left.add(avatar);
        left.add(titlePanel);

        usernameLabel = new JLabel("User: " + chatBot.getUser().getDisplayName());
        usernameLabel.setFont(ThemeManager.FONT_SMALL);
        usernameLabel.setForeground(ThemeManager.TEXT_SECONDARY);

        header.add(left, BorderLayout.WEST);
        header.add(usernameLabel, BorderLayout.EAST);
        return header;
    }

    private JScrollPane createChatArea() {
        chatPanel = new JPanel();
        chatPanel.setLayout(new javax.swing.BoxLayout(chatPanel, javax.swing.BoxLayout.Y_AXIS));
        chatPanel.setBackground(ThemeManager.BACKGROUND);
        chatPanel.setBorder(new EmptyBorder(12, 0, 12, 0));

        scrollPane = new JScrollPane(chatPanel);
        scrollPane.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, ThemeManager.BORDER));
        scrollPane.getViewport().setBackground(ThemeManager.BACKGROUND);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        typingIndicator = new TypingIndicatorPanel();
        chatPanel.add(typingIndicator);

        return scrollPane;
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(ThemeManager.PANEL);
        panel.setBorder(new EmptyBorder(14, 16, 10, 16));

        inputField = new JTextField();
        inputField.setFont(ThemeManager.FONT_BODY);
        inputField.setBackground(ThemeManager.INPUT_BG);
        inputField.setForeground(ThemeManager.TEXT_PRIMARY);
        inputField.setCaretColor(ThemeManager.TEXT_PRIMARY);
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER, 1, true),
                new EmptyBorder(10, 14, 10, 14)));
        inputField.addActionListener(e -> sendMessage());

        sendButton = new ModernButton("Send", ThemeManager.ACCENT, ThemeManager.ACCENT_HOVER);
        sendButton.addActionListener(e -> sendMessage());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(new ModernButton("Clear", ThemeManager.DANGER,
                new Color(220, 80, 80)) {{
            addActionListener(e -> clearChat());
        }});
        buttonPanel.add(new ModernButton("Save", ThemeManager.BOT_BUBBLE,
                new Color(70, 70, 82)) {{
            addActionListener(e -> saveChat());
        }});
        buttonPanel.add(sendButton);

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);
        return panel;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(ThemeManager.PANEL);
        footer.setBorder(new EmptyBorder(6, 16, 10, 16));

        statsLabel = new JLabel(chatBot.getStats().getSummary());
        statsLabel.setFont(ThemeManager.FONT_SMALL);
        statsLabel.setForeground(ThemeManager.TEXT_MUTED);

        JLabel hint = new JLabel("Press Enter to send  •  Type 'help' for commands");
        hint.setFont(ThemeManager.FONT_SMALL);
        hint.setForeground(ThemeManager.TEXT_MUTED);

        footer.add(statsLabel, BorderLayout.WEST);
        footer.add(hint, BorderLayout.EAST);
        return footer;
    }

    private void showWelcomeMessage() {
        String welcome = chatBot.getWelcomeMessage();
        addMessageBubble(new Message(welcome, MessageType.BOT, chatBot.getBotName(),
                java.time.LocalDateTime.now()));
        updateStats();
    }

    private void sendMessage() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) return;

        inputField.setText("");
        setInputEnabled(false);

        Message userMsg = new Message(text, MessageType.USER,
                chatBot.getUser().getDisplayName());
        addMessageBubble(userMsg);
        updateUsername();
        updateStats();

        typingIndicator.start();
        statusLabel.setText("Typing...");
        statusLabel.setForeground(ThemeManager.ACCENT);

        int delay = 600 + (int) (Math.random() * 800);
        new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() throws Exception {
                Thread.sleep(delay);
                return chatBot.processInput(text);
            }

            @Override
            protected void done() {
                try {
                    String response = get();
                    List<Message> messages = chatBot.getChatHistory().getMessages();
                    Message botMsg = messages.get(messages.size() - 1);
                    typingIndicator.stop();
                    addMessageBubble(botMsg);
                } catch (Exception ex) {
                    typingIndicator.stop();
                    addSystemMessage("Error: " + ex.getMessage());
                } finally {
                    statusLabel.setText("Online");
                    statusLabel.setForeground(ThemeManager.SUCCESS);
                    setInputEnabled(true);
                    inputField.requestFocus();
                    updateStats();
                }
            }
        }.execute();
    }

    private void addMessageBubble(Message message) {
        ChatBubblePanel bubble = new ChatBubblePanel(message);
        int index = chatPanel.getComponentCount() - 1;
        if (index >= 0 && chatPanel.getComponent(index) == typingIndicator) {
            chatPanel.add(bubble, index);
        } else {
            chatPanel.add(bubble);
        }
        chatPanel.revalidate();
        chatPanel.repaint();
        scrollToBottom();
    }

    private void addSystemMessage(String text) {
        addMessageBubble(new Message(text, MessageType.SYSTEM, "System"));
    }

    private void scrollToBottom() {
        SwingUtilities.invokeLater(() -> {
            JScrollPane scroll = scrollPane;
            javax.swing.JScrollBar bar = scroll.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }

    private void clearChat() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Clear all messages?", "Clear Chat",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            chatBot.resetConversation();
            chatPanel.removeAll();
            chatPanel.add(typingIndicator);
            showWelcomeMessage();
            updateStats();
        }
    }

    private void saveChat() {
        try {
            Path saved = fileManager.saveChatHistory(chatBot.getChatHistory());
            addSystemMessage("Conversation saved to: " + saved.toAbsolutePath());
            JOptionPane.showMessageDialog(this,
                    "Chat saved successfully!\n" + saved.toAbsolutePath(),
                    "Save Complete", JOptionPane.INFORMATION_MESSAGE);
        } catch (FileOperationException e) {
            JOptionPane.showMessageDialog(this,
                    "Failed to save: " + e.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStats() {
        statsLabel.setText(chatBot.getStats().getSummary());
    }

    private void updateUsername() {
        usernameLabel.setText("User: " + chatBot.getUser().getDisplayName());
    }

    private void setInputEnabled(boolean enabled) {
        inputField.setEnabled(enabled);
        sendButton.setEnabled(enabled);
    }
}
