package com.ticketpro.gui;

import com.ticketpro.logic.SistemaEventos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Main extends JFrame {

    private final SistemaEventos sistema;
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    private PanelEventos panelEventos;
    private PanelCrearEvento panelCrearEvento;
    private PanelPago panelPago;
    private PanelMisCompras panelMisCompras;
    private PanelReserva panelReserva;

    public Main(SistemaEventos sistema) {
        this.sistema = sistema;
    }

    public void iniciar() {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {}
            buildAndShow();
        });
    }

    private void buildAndShow() {
        setTitle("TicketPro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 720);
        setMinimumSize(new Dimension(800, 580));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sidebar
        sidebarPanel = buildSidebar();
        add(sidebarPanel, BorderLayout.WEST);

        // Content
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UITheme.BG_CONTENT);

        panelEventos    = new PanelEventos(sistema);
        panelCrearEvento = new PanelCrearEvento(sistema);
        panelPago        = new PanelPago(sistema);
        panelMisCompras  = new PanelMisCompras(sistema);
        panelReserva     = new PanelReserva(sistema);

        contentPanel.add(panelEventos,    "eventos");
        contentPanel.add(panelCrearEvento,"crearEvento");
        contentPanel.add(panelPago,       "pago");
        contentPanel.add(panelMisCompras, "misCompras");
        contentPanel.add(panelReserva,    "reserva");

        add(contentPanel, BorderLayout.CENTER);

        cardLayout.show(contentPanel, "eventos");
        setVisible(true);
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(UITheme.BG_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(new EmptyBorder(0, 0, 0, 0));

        // Brand
        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        brandPanel.setBackground(UITheme.BG_SIDEBAR);
        brandPanel.setBorder(new EmptyBorder(28, 10, 28, 10));
        JLabel brand = UITheme.createLabel("TicketPro", UITheme.FONT_BRAND, UITheme.TEXT_LIGHT);
        brandPanel.add(brand);
        sidebar.add(brandPanel);

        // Nav items
        addNavItem(sidebar, "Eventos",          "eventos",     true);
        addNavItem(sidebar, "Crear Evento",     "crearEvento", false);
        addNavItem(sidebar, "Comprar Boletas",  "reserva",     false);
        addNavItem(sidebar, "Confirmar Pago",   "pago",        false);
        addNavItem(sidebar, "Mis Compras",      "misCompras",  false);

        sidebar.add(Box.createVerticalGlue());
        return sidebar;
    }

    private void addNavItem(JPanel sidebar, String texto, String panel, boolean selected) {
        JPanel item = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
            }
        };
        item.setBackground(selected ? UITheme.ACCENT_PURPLE : UITheme.BG_SIDEBAR);
        item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        item.setPreferredSize(new Dimension(220, 60));
        item.setBorder(new EmptyBorder(0, 0, 0, 0));
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel lbl = UITheme.createLabel("  " + texto, UITheme.FONT_NAV, UITheme.TEXT_LIGHT);
        lbl.setBorder(new EmptyBorder(0, 22, 0, 0));
        item.add(lbl, BorderLayout.CENTER);

        item.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                selectNav(sidebar, item, panel);
            }
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (!item.getBackground().equals(UITheme.ACCENT_PURPLE)) {
                    item.setBackground(new Color(45, 45, 55));
                }
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (!item.getBackground().equals(UITheme.ACCENT_PURPLE)) {
                    item.setBackground(UITheme.BG_SIDEBAR);
                }
            }
        });

        sidebar.add(item);
    }

    private void selectNav(JPanel sidebar, JPanel selectedItem, String panelName) {
        // Deselect all
        for (Component c : sidebar.getComponents()) {
            if (c instanceof JPanel p && p != selectedItem) {
                p.setBackground(UITheme.BG_SIDEBAR);
            }
        }
        selectedItem.setBackground(UITheme.ACCENT_PURPLE);

        // Refresh data if needed
        if (panelName.equals("eventos")) panelEventos.actualizarLista();
        if (panelName.equals("reserva")) panelReserva.cargarEventos();

        cardLayout.show(contentPanel, panelName);
    }

    public static void main(String[] args) {
        // Entry point para ejecución standalone sin Spring
        System.out.println("Use TicketProApplication para ejecutar con Spring Boot.");
    }
}
