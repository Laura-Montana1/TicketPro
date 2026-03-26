package com.ticketpro.gui;

import com.ticketpro.logic.SistemaEventos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PanelPago extends JPanel {

    private final SistemaEventos sistema;
    private JTextField txtCedula;
    private JTextField txtMonto;
    private JTextArea txtResultado;

    public PanelPago(SistemaEventos sistema) {
        this.sistema = sistema;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_CONTENT);
        construirUI();
    }

    private void construirUI() {
        JLabel titulo = UITheme.createLabel("Confirmar Pago", UITheme.FONT_TITLE, UITheme.TEXT_DARK);
        titulo.setBorder(new EmptyBorder(24, 28, 10, 28));
        add(titulo, BorderLayout.NORTH);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(248, 248, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1),
            new EmptyBorder(32, 36, 32, 36)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Descripción
        JLabel desc = UITheme.createLabel(
            "Ingrese el ID de la compra y el monto a pagar para confirmar su reserva.",
            UITheme.FONT_BODY, UITheme.TEXT_GRAY);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(desc, gbc);

        // Cédula (ID Compra)
        gbc.gridwidth = 1; gbc.gridy = 1;
        gbc.gridx = 0;
        card.add(UITheme.createLabel("ID de Compra:", UITheme.FONT_LABEL, UITheme.TEXT_DARK), gbc);
        txtCedula = UITheme.createTextField();
        txtCedula.setPreferredSize(new Dimension(300, 32));
        txtCedula.setToolTipText("Ej: COMP-0001");
        gbc.gridx = 1;
        card.add(txtCedula, gbc);

        // Monto
        gbc.gridy = 2; gbc.gridx = 0;
        card.add(UITheme.createLabel("Monto ($):", UITheme.FONT_LABEL, UITheme.TEXT_DARK), gbc);
        txtMonto = UITheme.createTextField();
        txtMonto.setPreferredSize(new Dimension(300, 32));
        gbc.gridx = 1;
        card.add(txtMonto, gbc);

        // Resultado
        txtResultado = UITheme.createTextArea();
        txtResultado.setRows(4);
        JScrollPane scrollRes = new JScrollPane(txtResultado);
        scrollRes.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_LIGHT));
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        card.add(scrollRes, gbc);

        // Botones
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setOpaque(false);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(UITheme.FONT_BODY);
        btnLimpiar.addActionListener(e -> registrarPago());

        JButton btnPagar = UITheme.createPrimaryButton("Confirmar Pago");
        btnPagar.setPreferredSize(new Dimension(160, 38));
        btnPagar.addActionListener(e -> registrarPago());

        btnPanel.add(btnLimpiar);
        btnPanel.add(btnPagar);

        gbc.gridy = 4;
        card.add(btnPanel, gbc);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setBackground(UITheme.BG_CONTENT);
        wrapper.setBorder(new EmptyBorder(10, 20, 20, 20));
        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);
    }

    private void registrarPago() {
        String idCompra = txtCedula.getText().trim();
        String montoStr = txtMonto.getText().trim();

        if (idCompra.isEmpty() || montoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double monto = Double.parseDouble(montoStr);
            boolean ok = sistema.registrarPago(idCompra, monto);
            if (ok) {
                txtResultado.setBackground(new Color(220, 245, 220));
                txtResultado.setText("✅ Pago registrado exitosamente!\n"
                    + "Compra: " + idCompra + "\n"
                    + "Monto pagado: $" + String.format("%.2f", monto) + "\n"
                    + "Sus boletas han sido confirmadas como VENDIDAS.");
            } else {
                txtResultado.setBackground(new Color(255, 230, 230));
                txtResultado.setText("❌ No se pudo registrar el pago.\n"
                    + "Verifique que el ID de compra sea correcto y que la reserva esté activa.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El monto debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
