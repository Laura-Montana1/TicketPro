package com.ticketpro.dto;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "eventos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    @Column(nullable = false)
    private String lugar;

    private String patrocinador;

    // Relacion uno a muchos: un Evento tiene muchas Zonas
    @OneToMany(mappedBy = "evento", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    private List<Zona> zonas = new ArrayList<>();

    public void agregarZona(Zona z) {
        z.setEvento(this);
        zonas.add(z);
    }

    public Zona getZona(String nombre) {
        return zonas.stream()
                .filter(z -> z.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    public String getInfoDisponibilidad() {
        StringBuilder sb = new StringBuilder();
        for (Zona z : zonas) {
            sb.append(z.getNombre())
              .append(": ").append(z.getBoletasDisponibles())
              .append(" disponibles @ $").append(z.getPrecio())
              .append(" | ");
        }
        return sb.toString();
    }
}
