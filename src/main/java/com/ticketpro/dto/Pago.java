package com.ticketpro.dto;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetodoPago metodoPago;

    @Column(nullable = false)
    private double monto;

    @Column(nullable = false)
    private LocalDateTime fechaPago;

    // Relacion uno a uno: un Pago pertenece a una Compra
    @OneToOne(mappedBy = "pago")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Compra compra;
}
