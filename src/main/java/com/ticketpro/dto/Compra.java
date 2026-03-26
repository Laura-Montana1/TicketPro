package com.ticketpro.dto;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "compras")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Compra {

    @Id
    private String idCompra;

    @Column(nullable = false)
    private LocalDateTime fechaCompra;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private EstadoCompra estado = EstadoCompra.RESERVADA;

    @Column(nullable = false)
    private double valorTotal;

    private LocalDateTime fechaLimite;

    // Relacion uno a muchos: una Compra tiene muchas Boletas
    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @Builder.Default
    private List<Boleta> boletas = new ArrayList<>();

    // Relacion muchos a uno: muchas Compras pertenecen a un Comprador
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comprador_cedula")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Comprador comprador;

    @Enumerated(EnumType.STRING)
    private MetodoPago metodoPago;

    // Relacion uno a uno: una Compra tiene un Pago
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pago_id")
    private Pago pago;

    public void setBoletas(List<Boleta> list) {
        this.boletas = list;
        boletas.forEach(b -> b.setCompra(this));
    }

    public void setComprador(Comprador c) {
        this.comprador = c;
    }

    public void liberarBoletasSiExpirada() {
        if (fechaLimite != null && LocalDateTime.now().isAfter(fechaLimite)) {
            estado = EstadoCompra.EXPIRADA;
            boletas.forEach(b -> {
                b.setEstado(EstadoBoleta.DISPONIBLE);
                b.setCompra(null);
            });
        }
    }

    public void registrarPago(Pago p) {
        this.pago = p;
        this.metodoPago = p.getMetodoPago();
        this.estado = EstadoCompra.PAGADA;
        boletas.forEach(b -> b.setEstado(EstadoBoleta.VENDIDA));
    }
}
