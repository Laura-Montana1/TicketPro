package com.ticketpro.dto;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "boletas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Boleta {

    @Id
    private String idBoleta;

    // Relacion muchos a uno: muchas Boletas pertenecen a una Zona
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zona_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Zona zona;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private EstadoBoleta estado = EstadoBoleta.DISPONIBLE;

    // Relacion muchos a uno: muchas Boletas pertenecen a una Compra (puede ser null)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compra_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Compra compra;
}
