package com.ticketpro.dto;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "zonas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Zona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private double precio;

    @Column(nullable = false)
    private int capacidad;

    // Relacion muchos a uno: muchas Zonas pertenecen a un Evento
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Evento evento;

    // Relacion uno a muchos: una Zona tiene muchas Boletas
    @OneToMany(mappedBy = "zona", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    private List<Boleta> boletas = new ArrayList<>();

    public boolean hayDisponibles(int n) {
        return getBoletasDisponibles() >= n;
    }

    public int getBoletasDisponibles() {
        return (int) boletas.stream()
                .filter(b -> b.getEstado() == EstadoBoleta.DISPONIBLE)
                .count();
    }

    public List<Boleta> reservarBoletas(int n, Compra c) {
        List<Boleta> disponibles = boletas.stream()
                .filter(b -> b.getEstado() == EstadoBoleta.DISPONIBLE)
                .limit(n)
                .collect(Collectors.toList());
        disponibles.forEach(b -> {
            b.setEstado(EstadoBoleta.RESERVADA);
            b.setCompra(c);
        });
        return disponibles;
    }
}
