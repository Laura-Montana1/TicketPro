package com.ticketpro.gui;

import com.ticketpro.dto.Evento;
import com.ticketpro.dto.MetodoPago;
import com.ticketpro.dto.Zona;
import com.ticketpro.logic.SistemaEventos;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PanelReserva extends JPanel {

    private final SistemaEventos sistema;

    private Evento eventoSeleccionado;

    private JLabel lblTituloEvento;
    private JComboBox<String> cmbEvento;
    private JComboBox<String> cmbZona;
    private JSpinner spnCantidad;
    private JComboBox<MetodoPago> cmbMetodoPago;
    private JTextField txtNombre;
    private JTextField txtCedula;
    private JTextArea txtResultado;

    public PanelReserva(SistemaEventos sistema) {
        this.sistema = sistema;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_CONTENT);
        construirUI();
    }

    private void construirUI() {
        // Título
        JLabel titulo = UITheme.createLabel("Reservar Boletas", UITheme.FONT_TITLE, UITheme.TEXT_DARK);
        titulo.setBorder(new EmptyBorder(24, 28, 10, 28));
        add(titulo, BorderLayout.NORTH);

        // Form card
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(248, 248, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1),
            new EmptyBorder(28, 32, 28, 32)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Evento
        addFormRow(card, gbc, row++, "Evento:", cmbEvento = new JComboBox<>());
        cmbEvento.setFont(UITheme.FONT_BODY);

        // Zona
        addFormRow(card, gbc, row++, "Zona:", cmbZona = new JComboBox<>(new String[]{"Zona A", "Zona B", "Zona C"}));
        cmbZona.setFont(UITheme.FONT_BODY);

        // Cantidad
        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        spnCantidad.setFont(UITheme.FONT_BODY);
        addFormRow(card, gbc, row++, "Cantidad:", spnCantidad);

        // Método de pago
        cmbMetodoPago = UITheme.createComboBox(MetodoPago.values());
        addFormRow(card, gbc, row++, "Método de Pago:", cmbMetodoPago);

        // Nombre comprador
        txtNombre = UITheme.createTextField();
        addFormRow(card, gbc, row++, "Nombre:", txtNombre);

        // Cédula
        txtCedula = UITheme.createTextField();
        addFormRow(card, gbc, row++, "Cédula:", txtCedula);

        // Resultado
        txtResultado = UITheme.createTextArea();
        txtResultado.setRows(3);
        txtResultado.setBackground(new Color(230, 245, 230));
        JScrollPane scrollRes = new JScrollPane(txtResultado);
        scrollRes.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_LIGHT));
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        card.add(scrollRes, gbc);
        row++;

        // Botones
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setOpaque(false);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(UITheme.FONT_BODY);
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        JButton btnReservar = UITheme.createPrimaryButton("Realizar Reserva");
        btnReservar.setPreferredSize(new Dimension(160, 38));
        btnReservar.addActionListener(e -> realizarReserva());

        btnPanel.add(btnLimpiar);
        btnPanel.add(btnReservar);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        card.add(btnPanel, gbc);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setBackground(UITheme.BG_CONTENT);
        wrapper.setBorder(new EmptyBorder(10, 20, 20, 20));
        wrapper.add(card);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        cargarEventos();
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, Component field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1; gbc.weightx = 0;
        JLabel lbl = UITheme.createLabel(labelText, UITheme.FONT_LABEL, UITheme.TEXT_DARK);
        lbl.setPreferredSize(new Dimension(140, 30));
        panel.add(lbl, gbc);

        gbc.gridx = 1; gbc.weightx = 1;
        if (field instanceof JTextField tf) tf.setPreferredSize(new Dimension(300, 32));
        panel.add(field, gbc);
    }

    public void cargarEventos() {
        cmbEvento.removeAllItems();
        List<Evento> eventos = sistema.getEventos();
        for (Evento e : eventos) {
            cmbEvento.addItem(e.getNombre());
        }
    }

    public void setEvento(Evento e) {
        this.eventoSeleccionado = e;
        for (int i = 0; i < cmbEvento.getItemCount(); i++) {
            if (cmbEvento.getItemAt(i).equals(e.getNombre())) {
                cmbEvento.setSelectedIndex(i);
                break;
            }
        }
    }

    private void realizarReserva() {
        String eventoNombre = (String) cmbEvento.getSelectedItem();
        String zonaNombre   = (String) cmbZona.getSelectedItem();
        int cantidad        = (int) spnCantidad.getValue();
        MetodoPago metodo   = (MetodoPago) cmbMetodoPago.getSelectedItem();
        String nombre       = txtNombre.getText().trim();
        String cedula       = txtCedula.getText().trim();

        if (nombre.isEmpty() || cedula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete Nombre y Cédula.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String idCompra = sistema.reservarBoletas(eventoNombre, zonaNombre, cantidad, metodo, nombre, cedula);
            if (idCompra.startsWith("COMP-")) {
                txtResultado.setBackground(new Color(220, 245, 220));
                txtResultado.setText("✅ Reserva exitosa!\n"
                    + "ID Compra: " + idCompra + "\n"
                    + "Evento: " + eventoNombre + " | Zona: " + zonaNombre
                    + " | Cantidad: " + cantidad + "\n"
                    + "Recuerde confirmar el pago antes de que expire su reserva.");
            } else {
                txtResultado.setBackground(new Color(255, 230, 230));
                txtResultado.setText("❌ Error: " + idCompra);
            }
        } catch (Exception ex) {
            txtResultado.setBackground(new Color(255, 230, 230));
            txtResultado.setText("❌ Error: " + ex.getMessage());
        }
    }

    public void limpiarFormulario() {
        txtNombre.setText("");
        txtCedula.setText("");
        spnCantidad.setValue(1);
        txtResultado.setText("");
        txtResultado.setBackground(new Color(230, 245, 230));
    }
}
