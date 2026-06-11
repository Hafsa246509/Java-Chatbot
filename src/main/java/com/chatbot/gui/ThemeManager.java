package com.chatbot.gui;

import java.awt.Color;
import java.awt.Font;

/**
 * Centralized dark theme colors and fonts for a modern chat UI.
 */
public final class ThemeManager {

    public static final Color BACKGROUND = new Color(30, 30, 36);
    public static final Color PANEL = new Color(40, 40, 48);
    public static final Color INPUT_BG = new Color(50, 50, 58);
    public static final Color BORDER = new Color(60, 60, 70);

    public static final Color USER_BUBBLE = new Color(59, 130, 246);
    public static final Color BOT_BUBBLE = new Color(55, 55, 65);
    public static final Color SYSTEM_BUBBLE = new Color(45, 55, 45);

    public static final Color TEXT_PRIMARY = new Color(240, 240, 245);
    public static final Color TEXT_SECONDARY = new Color(160, 165, 175);
    public static final Color TEXT_MUTED = new Color(120, 125, 135);

    public static final Color ACCENT = new Color(99, 102, 241);
    public static final Color ACCENT_HOVER = new Color(129, 132, 255);
    public static final Color DANGER = new Color(239, 68, 68);
    public static final Color SUCCESS = new Color(34, 197, 94);

    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);

    private ThemeManager() {}
}
