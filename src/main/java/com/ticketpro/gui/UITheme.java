package com.ticketpro.gui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UITheme {

    // Paleta de colores (basada en el prototipo)
    public static final Color BG_DARK       = new Color(30, 30, 35);
    public static final Color BG_SIDEBAR    = new Color(22, 22, 28);
    public static final Color BG_CARD       = new Color(245, 245, 248);
    public static final Color BG_CONTENT    = new Color(255, 255, 255);
    public static final Color ACCENT_PURPLE = new Color(148, 103, 158);
    public static final Color ACCENT_HOVER  = new Color(125, 82, 134);
    public static final Color ACCENT_TEAL   = new Color(100, 160, 160);
    public static final Color ACCENT_RED    = new Color(220, 60, 60);
    public static final Color TEXT_LIGHT    = new Color(240, 240, 245);
    public static final Color TEXT_DARK     = new Color(40, 40, 50);
    public static final Color TEXT_GRAY     = new Color(120, 120, 135);
    public static final Color BTN_DISABLED  = new Color(180, 160, 185);
    public static final Color BORDER_LIGHT  = new Color(220, 220, 228);

    // Fuentes
    public static final Font FONT_TITLE    = new Font("Segoe UI", Font.BOLD, 26);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONT_BODY     = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL    = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_NAV      = new Font("Segoe UI", Font.PLAIN, 16);
    public static final Font FONT_NAV_BOLD = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_BRAND    = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_LABEL    = new Font("Segoe UI", Font.BOLD, 13);

    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(ACCENT_PURPLE);
        btn.setForeground(Color.WHITE);
        btn.setFont(FONT_SUBTITLE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    public static JButton createDisabledButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(BTN_DISABLED);
        btn.setForeground(Color.WHITE);
        btn.setFont(FONT_SUBTITLE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setEnabled(false);
        btn.setOpaque(true);
        return btn;
    }

    public static JButton createDangerButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(ACCENT_RED);
        btn.setForeground(Color.WHITE);
        btn.setFont(FONT_BODY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    public static JLabel createLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(color);
        return lbl;
    }

    public static JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1),
            new EmptyBorder(6, 10, 6, 10)
        ));
        return field;
    }

    public static JTextArea createTextArea() {
        JTextArea area = new JTextArea();
        area.setFont(FONT_BODY);
        area.setForeground(TEXT_DARK);
        area.setBackground(Color.WHITE);
        area.setBorder(new EmptyBorder(6, 10, 6, 10));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    public static <T> JComboBox<T> createComboBox(T[] items) {
        JComboBox<T> combo = new JComboBox<>(items);
        combo.setFont(FONT_BODY);
        combo.setBackground(Color.WHITE);
        return combo;
    }

    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1),
            new EmptyBorder(16, 20, 16, 20)
        );
    }

    /** Panel con fondo redondeado simulado */
    public static JPanel createCard() {
        JPanel card = new JPanel();
        card.setBackground(BG_CARD);
        card.setBorder(cardBorder());
        return card;
    }

    public static JPanel createZonaBadge(String zonaNombre, int disponibles, double precio) {
        JPanel badge = new JPanel(new GridLayout(3, 1, 0, 1));
        badge.setBackground(ACCENT_TEAL);
        badge.setBorder(new EmptyBorder(6, 12, 6, 12));

        JLabel lblNombre = new JLabel(zonaNombre, SwingConstants.CENTER);
        lblNombre.setFont(FONT_LABEL);
        lblNombre.setForeground(Color.WHITE);

        JLabel lblPrecio = new JLabel("$ " + (int) precio, SwingConstants.CENTER);
        lblPrecio.setFont(FONT_SUBTITLE);
        lblPrecio.setForeground(Color.WHITE);

        JLabel lblDisp = new JLabel(disponibles + " disponibles", SwingConstants.CENTER);
        lblDisp.setFont(FONT_SMALL);
        lblDisp.setForeground(new Color(200, 235, 235));

        badge.add(lblNombre);
        badge.add(lblPrecio);
        badge.add(lblDisp);
        return badge;
    }
}
