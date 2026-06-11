package com.chatbot.gui;

import com.chatbot.Message;
import com.chatbot.model.MessageType;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Custom chat bubble component resembling modern messaging apps.
 */
public class ChatBubblePanel extends JPanel {

    private final Message message;

    public ChatBubblePanel(Message message) {
        this.message = message;
        setLayout(new BorderLayout());
        setOpaque(false);
        setBorder(new EmptyBorder(4, 12, 4, 12));

        boolean isUser = message.getType() == MessageType.USER;
        setLayout(new FlowLayout(isUser ? FlowLayout.RIGHT : FlowLayout.LEFT, 0, 0));

        JPanel bubble = new RoundedPanel(getBubbleColor(message.getType()));
        bubble.setLayout(new BorderLayout(0, 4));
        bubble.setBorder(new EmptyBorder(10, 14, 10, 14));

        JLabel senderLabel = new JLabel(
                message.getSenderName() + "  •  " + message.getFormattedTimestamp());
        senderLabel.setFont(ThemeManager.FONT_SMALL);
        senderLabel.setForeground(ThemeManager.TEXT_SECONDARY);

        JLabel contentLabel = new JLabel("<html><body style='width:280px'>" +
                escapeHtml(message.getContent()) + "</body></html>");
        contentLabel.setFont(ThemeManager.FONT_BODY);
        contentLabel.setForeground(ThemeManager.TEXT_PRIMARY);

        bubble.add(senderLabel, BorderLayout.NORTH);
        bubble.add(contentLabel, BorderLayout.CENTER);

        add(bubble);
    }

    private Color getBubbleColor(MessageType type) {
        switch (type) {
            case USER:
                return ThemeManager.USER_BUBBLE;
            case BOT:
                return ThemeManager.BOT_BUBBLE;
            case SYSTEM:
            default:
                return ThemeManager.SYSTEM_BUBBLE;
        }
    }

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\n", "<br/>");
    }

    public Message getMessage() {
        return message;
    }

    private static class RoundedPanel extends JPanel {
        private final Color bg;

        RoundedPanel(Color bg) {
            this.bg = bg;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            g2.dispose();
            super.paintComponent(g);
        }

        @Override
        public Dimension getMaximumSize() {
            return new Dimension(380, super.getMaximumSize().height);
        }
    }
}
