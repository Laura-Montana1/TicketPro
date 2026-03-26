package com.ticketpro.gui;

import com.ticketpro.dto.Evento;
import com.ticketpro.dto.Zona;
import com.ticketpro.logic.SistemaEventos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class PanelEventos extends JPanel {

    private final SistemaEventos sistema;
    private JPanel listaPanel;

    public PanelEventos(SistemaEventos sistema) {
        this.sistema = sistema;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_CONTENT);

        // Título
        JLabel titulo = UITheme.createLabel("Eventos Disponibles", UITheme.FONT_TITLE, UITheme.TEXT_DARK);
        titulo.setBorder(new EmptyBorder(24, 28, 16, 28));
        add(titulo, BorderLayout.NORTH);

        // Lista scrollable
        listaPanel = new JPanel();
        listaPanel.setLayout(new BoxLayout(listaPanel, BoxLayout.Y_AXIS));
        listaPanel.setBackground(UITheme.BG_CONTENT);
        listaPanel.setBorder(new EmptyBorder(0, 20, 20, 20));

        JScrollPane scroll = new JScrollPane(listaPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBackground(UITheme.BG_CONTENT);
        add(scroll, BorderLayout.CENTER);

        actualizarLista();
    }

    public void actualizarLista() {
        listaPanel.removeAll();
        List<Evento> eventos = sistema.getEventos();

        for (Evento e : eventos) {
            listaPanel.add(crearCardEvento(e));
            listaPanel.add(Box.createVerticalStrut(14));
        }

        listaPanel.revalidate();
        listaPanel.repaint();
    }

    private JPanel crearCardEvento(Evento e) {
        JPanel card = new JPanel(new BorderLayout(12, 0));
        card.setBackground(new Color(240, 240, 245));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1),
            new EmptyBorder(18, 22, 18, 22)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));

        // Columna izquierda - info
        JPanel infoPanel = new JPanel(new GridLayout(5, 1, 0, 6));
        infoPanel.setOpaque(false);

        // Nombre + badge si ya pasó
        JPanel nameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        nameRow.setOpaque(false);
        JLabel nombre = UITheme.createLabel(e.getNombre(), UITheme.FONT_SUBTITLE, UITheme.TEXT_DARK);
        nameRow.add(nombre);

        boolean pasado = e.getFecha().isBefore(LocalDate.now());
        if (pasado) {
            JLabel badge = new JLabel("  Evento Iniciado  ");
            badge.setFont(UITheme.FONT_SMALL);
            badge.setForeground(Color.WHITE);
            badge.setBackground(UITheme.ACCENT_RED);
            badge.setOpaque(true);
            badge.setBorder(new EmptyBorder(3, 8, 3, 8));
            nameRow.add(Box.createHorizontalStrut(10));
            nameRow.add(badge);
        }
        infoPanel.add(nameRow);

        infoPanel.add(createInfoRow("Fecha:", e.getFecha().toString()));
        infoPanel.add(createInfoRow("Lugar:", e.getLugar()));
        infoPanel.add(createInfoRow("Patrocinador:", e.getPatrocinador() != null ? e.getPatrocinador() : "—"));

        // Zonas
        JPanel zonasRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        zonasRow.setOpaque(false);
        JLabel lblZonas = UITheme.createLabel("Disponibilidad por Zonas:", UITheme.FONT_LABEL, UITheme.TEXT_DARK);
        zonasRow.add(lblZonas);
        zonasRow.add(Box.createHorizontalStrut(10));
        for (Zona z : e.getZonas()) {
            JPanel badge = UITheme.createZonaBadge(z.getNombre(), z.getBoletasDisponibles(), z.getPrecio());
            zonasRow.add(badge);
            zonasRow.add(Box.createHorizontalStrut(8));
        }
        infoPanel.add(zonasRow);

        card.add(infoPanel, BorderLayout.CENTER);

        // Botón derecha
        JPanel btnPanel = new JPanel(new GridBagLayout());
        btnPanel.setOpaque(false);
        btnPanel.setPreferredSize(new Dimension(140, 80));

        boolean disponible = !pasado && e.getZonas().stream().anyMatch(z -> z.getBoletasDisponibles() > 0);

        if (disponible) {
            JButton btnReservar = UITheme.createPrimaryButton("Reservar");
            btnReservar.setPreferredSize(new Dimension(120, 45));
            btnReservar.addActionListener(ev -> {
                // Navegar al panel de reserva
                Container parent = getParent();
                if (parent instanceof JPanel mainContent) {
                    CardLayout cl = (CardLayout) mainContent.getLayout();
                    cl.show(mainContent, "reserva");
                    // Pasar evento seleccionado
                    for (Component comp : mainContent.getComponents()) {
                        if (comp instanceof PanelReserva pr) {
                            pr.setEvento(e);
                        }
                    }
                }
            });
            btnPanel.add(btnReservar);
        } else {
            JButton btnNo = UITheme.createDisabledButton("No Disponible");
            btnNo.setPreferredSize(new Dimension(130, 45));
            btnPanel.add(btnNo);
        }

        card.add(btnPanel, BorderLayout.EAST);
        return card;
    }

    private JPanel createInfoRow(String label, String value) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        JLabel lbl = UITheme.createLabel(label + "  ", UITheme.FONT_LABEL, UITheme.TEXT_DARK);
        JLabel val = UITheme.createLabel(value, UITheme.FONT_BODY, UITheme.TEXT_GRAY);
        row.add(lbl);
        row.add(val);
        return row;
    }
}
