package com.ticketpro.dto;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "compradores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Comprador {

    @Id
    @Column(nullable = false, unique = true)
    private String cedula;

    @Column(nullable = false)
    private String nombre;

    private double valorTotal;

    // Relacion uno a muchos: un Comprador tiene muchas Compras
    @OneToMany(mappedBy = "comprador", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @Builder.Default
    private List<Compra> compras = new ArrayList<>();

    public void agregarCompra(Compra c) {
        c.setComprador(this);
        compras.add(c);
        valorTotal += c.getValorTotal();
    }
}
