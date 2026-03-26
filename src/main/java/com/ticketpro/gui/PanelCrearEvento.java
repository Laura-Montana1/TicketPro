package com.ticketpro.gui;

import com.ticketpro.logic.SistemaEventos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class PanelCrearEvento extends JPanel {

    private final SistemaEventos sistema;
    private JTextField txtNombre, txtFecha, txtHora, txtLugar, txtPatrocinador;
    private JTextField txtCapA, txtCapB, txtCapC;
    private JTextArea txtResultado;

    public PanelCrearEvento(SistemaEventos sistema) {
        this.sistema = sistema;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_CONTENT);
        construirUI();
    }

    private void construirUI() {
        JLabel titulo = UITheme.createLabel("Crear Nuevo Evento", UITheme.FONT_TITLE, UITheme.TEXT_DARK);
        titulo.setBorder(new EmptyBorder(24, 28, 10, 28));
        add(titulo, BorderLayout.NORTH);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(248, 248, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1),
            new EmptyBorder(28, 36, 28, 36)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtNombre      = addRow(card, gbc, 0, "Nombre del Evento:");
        txtFecha       = addRow(card, gbc, 1, "Fecha (YYYY-MM-DD):");
        txtHora        = addRow(card, gbc, 2, "Hora (HH:MM):");
        txtLugar       = addRow(card, gbc, 3, "Lugar:");
        txtPatrocinador = addRow(card, gbc, 4, "Patrocinador:");

        // Separador zonas
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JSeparator sep = new JSeparator();
        card.add(sep, gbc);

        gbc.gridwidth = 2;
        gbc.gridy = 6;
        card.add(UITheme.createLabel("Capacidad por Zonas", UITheme.FONT_SUBTITLE, UITheme.TEXT_DARK), gbc);

        gbc.gridwidth = 1;
        txtCapA = addRow(card, gbc, 7, "Zona A (VIP $200):");
        txtCapB = addRow(card, gbc, 8, "Zona B (General $100):");
        txtCapC = addRow(card, gbc, 9, "Zona C (Económica $50):");

        // Resultado
        txtResultado = UITheme.createTextArea();
        txtResultado.setRows(3);
        JScrollPane scrollRes = new JScrollPane(txtResultado);
        scrollRes.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_LIGHT));
        gbc.gridx = 0; gbc.gridy = 10; gbc.gridwidth = 2;
        card.add(scrollRes, gbc);

        // Botones
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setOpaque(false);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(UITheme.FONT_BODY);
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        JButton btnCrear = UITheme.createPrimaryButton("Crear Evento");
        btnCrear.setPreferredSize(new Dimension(140, 38));
        btnCrear.addActionListener(e -> crearEvento());

        btnPanel.add(btnLimpiar);
        btnPanel.add(btnCrear);
        gbc.gridy = 11;
        card.add(btnPanel, gbc);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setBackground(UITheme.BG_CONTENT);
        wrapper.setBorder(new EmptyBorder(10, 20, 20, 20));
        wrapper.add(card);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    private JTextField addRow(JPanel panel, GridBagConstraints gbc, int row, String label) {
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1; gbc.weightx = 0;
        JLabel lbl = UITheme.createLabel(label, UITheme.FONT_LABEL, UITheme.TEXT_DARK);
        lbl.setPreferredSize(new Dimension(190, 30));
        panel.add(lbl, gbc);
        JTextField field = UITheme.createTextField();
        field.setPreferredSize(new Dimension(280, 32));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(field, gbc);
        return field;
    }

    private void crearEvento() {
        try {
            String nombre      = txtNombre.getText().trim();
            LocalDate fecha    = LocalDate.parse(txtFecha.getText().trim());
            LocalTime hora     = LocalTime.parse(txtHora.getText().trim());
            String lugar       = txtLugar.getText().trim();
            String patroc      = txtPatrocinador.getText().trim();
            int capA           = Integer.parseInt(txtCapA.getText().trim());
            int capB           = Integer.parseInt(txtCapB.getText().trim());
            int capC           = Integer.parseInt(txtCapC.getText().trim());

            if (nombre.isEmpty() || lugar.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y Lugar son obligatorios.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            sistema.crearEvento(nombre, fecha, hora, lugar, patroc, capA, capB, capC);
            txtResultado.setBackground(new Color(220, 245, 220));
            txtResultado.setText("✅ Evento '" + nombre + "' creado exitosamente!\n"
                + "Boletas generadas: ZonaA=" + capA + ", ZonaB=" + capB + ", ZonaC=" + capC);
            limpiarFormulario();

        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha u hora inválido.\nFecha: YYYY-MM-DD  Hora: HH:MM", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Las capacidades deben ser números enteros.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            txtResultado.setBackground(new Color(255, 230, 230));
            txtResultado.setText("❌ Error: " + ex.getMessage());
        }
    }

    public void limpiarFormulario() {
        txtNombre.setText(""); txtFecha.setText(""); txtHora.setText("");
        txtLugar.setText(""); txtPatrocinador.setText("");
        txtCapA.setText(""); txtCapB.setText(""); txtCapC.setText("");
    }
}
