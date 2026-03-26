package com.ticketpro.gui;

import com.ticketpro.dto.Compra;
import com.ticketpro.logic.SistemaEventos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PanelMisCompras extends JPanel {

    private final SistemaEventos sistema;
    private JTextField txtCedula;
    private JTextArea txtHistorial;

    public PanelMisCompras(SistemaEventos sistema) {
        this.sistema = sistema;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_CONTENT);
        construirUI();
    }

    private void construirUI() {
        JLabel titulo = UITheme.createLabel("Mis Compras", UITheme.FONT_TITLE, UITheme.TEXT_DARK);
        titulo.setBorder(new EmptyBorder(24, 28, 10, 28));
        add(titulo, BorderLayout.NORTH);

        JPanel card = new JPanel(new BorderLayout(0, 16));
        card.setBackground(new Color(248, 248, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1),
            new EmptyBorder(28, 32, 28, 32)
        ));

        // Fila de búsqueda
        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchRow.setOpaque(false);
        searchRow.add(UITheme.createLabel("Cédula:", UITheme.FONT_LABEL, UITheme.TEXT_DARK));
        txtCedula = UITheme.createTextField();
        txtCedula.setPreferredSize(new Dimension(220, 32));
        searchRow.add(txtCedula);

        JButton btnBuscar = UITheme.createPrimaryButton("Buscar Historial");
        btnBuscar.setPreferredSize(new Dimension(160, 32));
        btnBuscar.addActionListener(e -> mostrarHistorial());
        searchRow.add(btnBuscar);
        card.add(searchRow, BorderLayout.NORTH);

        // Historial
        txtHistorial = UITheme.createTextArea();
        txtHistorial.setRows(18);
        txtHistorial.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtHistorial.setBackground(Color.WHITE);
        txtHistorial.setText("Ingrese su cédula y presione 'Buscar Historial' para ver sus compras.");
        JScrollPane scroll = new JScrollPane(txtHistorial);
        scroll.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_LIGHT));
        card.add(scroll, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.BG_CONTENT);
        wrapper.setBorder(new EmptyBorder(10, 20, 20, 20));
        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);
    }

    public void mostrarHistorial() {
        String cedula = txtCedula.getText().trim();
        if (cedula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese su cédula.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Compra> compras = sistema.listarComprasPorUsuario(cedula);
        if (compras.isEmpty()) {
            txtHistorial.setText("No se encontraron compras para la cédula: " + cedula);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════════════════════\n");
        sb.append("  HISTORIAL DE COMPRAS - Cédula: ").append(cedula).append("\n");
        sb.append("═══════════════════════════════════════════════════════\n\n");

        for (Compra c : compras) {
            sb.append("ID Compra   : ").append(c.getIdCompra()).append("\n");
            sb.append("Estado      : ").append(c.getEstado()).append("\n");
            sb.append("Fecha       : ").append(c.getFechaCompra()).append("\n");
            sb.append("Valor Total : $").append(String.format("%.2f", c.getValorTotal())).append("\n");
            sb.append("Método Pago : ").append(c.getMetodoPago()).append("\n");
            sb.append("Boletas     : ").append(c.getBoletas().size()).append(" boleta(s)\n");
            if (c.getFechaLimite() != null) {
                sb.append("Límite Pago : ").append(c.getFechaLimite()).append("\n");
            }
            sb.append("───────────────────────────────────────────────────\n");
        }

        txtHistorial.setText(sb.toString());
        txtHistorial.setCaretPosition(0);
    }
}
