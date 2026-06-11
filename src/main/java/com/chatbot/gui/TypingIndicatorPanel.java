package com.chatbot.gui;

import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Animated typing indicator simulating bot response delay.
 */
public class TypingIndicatorPanel extends JPanel {

    private static final int DOT_COUNT = 3;
    private static final int DOT_SIZE = 8;
    private static final int ANIMATION_MS = 400;

    private int activeDot;
    private Timer timer;

    public TypingIndicatorPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        setOpaque(false);
        setBorder(new EmptyBorder(8, 16, 8, 16));
        setPreferredSize(new Dimension(80, 32));
        setVisible(false);
    }

    public void start() {
        setVisible(true);
        activeDot = 0;
        if (timer == null) {
            timer = new Timer(ANIMATION_MS, e -> {
                activeDot = (activeDot + 1) % DOT_COUNT;
                repaint();
            });
        }
        timer.start();
        repaint();
    }

    public void stop() {
        if (timer != null) timer.stop();
        setVisible(false);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!isVisible()) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = 16;
        int y = getHeight() / 2 - DOT_SIZE / 2;
        for (int i = 0; i < DOT_COUNT; i++) {
            g2.setColor(i == activeDot ? ThemeManager.ACCENT : ThemeManager.TEXT_MUTED);
            g2.fillOval(x, y, DOT_SIZE, DOT_SIZE);
            x += DOT_SIZE + 6;
        }
        g2.dispose();
    }
}
