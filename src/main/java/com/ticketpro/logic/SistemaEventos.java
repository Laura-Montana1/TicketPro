package com.ticketpro.logic;

import com.ticketpro.configuracion.Configuracion;
import com.ticketpro.dto.*;
import com.ticketpro.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class SistemaEventos {

    private final EventoRepository eventoRepository;
    private final CompradorRepository compradorRepository;
    private final CompraRepository compraRepository;
    private final BoletaRepository boletaRepository;
    private final ZonaRepository zonaRepository;
    private final Configuracion configuracion;

    private int contadorIdCompra = 1;

    @Transactional
    public void crearEvento(String nombre, LocalDate fecha, LocalTime hora, String lugar,
                            String patrocinador, int capA, int capB, int capC) {
        Evento evento = Evento.builder()
                .nombre(nombre)
                .fecha(fecha)
                .hora(hora)
                .lugar(lugar)
                .patrocinador(patrocinador)
                .build();

        Zona zonaA = crearZona("Zona A", 200.0, capA);
        Zona zonaB = crearZona("Zona B", 100.0, capB);
        Zona zonaC = crearZona("Zona C", 50.0, capC);

        evento.agregarZona(zonaA);
        evento.agregarZona(zonaB);
        evento.agregarZona(zonaC);

        eventoRepository.save(evento);
        generarBoletas(zonaA);
        generarBoletas(zonaB);
        generarBoletas(zonaC);
    }

    private Zona crearZona(String nombre, double precio, int capacidad) {
        return Zona.builder()
                .nombre(nombre)
                .precio(precio)
                .capacidad(capacidad)
                .build();
    }

    private void generarBoletas(Zona zona) {
        for (int i = 1; i <= zona.getCapacidad(); i++) {
            String id = zona.getEvento().getNombre().substring(0, Math.min(3, zona.getEvento().getNombre().length())).toUpperCase()
                    + "-" + zona.getNombre().replace(" ", "") + "-" + String.format("%04d", i);
            Boleta b = Boleta.builder()
                    .idBoleta(id + "-" + System.nanoTime() % 10000)
                    .zona(zona)
                    .estado(EstadoBoleta.DISPONIBLE)
                    .build();
            zona.getBoletas().add(b);
            boletaRepository.save(b);
        }
        zonaRepository.save(zona);
    }

    @Transactional
    public String reservarBoletas(String eventoNombre, String zonaNombre, int cantidad,
                                  MetodoPago metodo, String nombre, String cedula) {
        Evento evento = eventoRepository.findByNombreIgnoreCase(eventoNombre)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado: " + eventoNombre));

        Zona zona = evento.getZona(zonaNombre);
        if (zona == null) return "Zona no encontrada";
        if (!zona.hayDisponibles(cantidad)) return "No hay suficientes boletas disponibles";

        Comprador comprador = compradorRepository.findByCedula(cedula)
                .orElseGet(() -> compradorRepository.save(
                        Comprador.builder().cedula(cedula).nombre(nombre).valorTotal(0).build()
                ));

        String idCompra = "COMP-" + String.format("%04d", contadorIdCompra++);
        double total = cantidad * zona.getPrecio();

        Compra compra = Compra.builder()
                .idCompra(idCompra)
                .fechaCompra(LocalDateTime.now())
                .estado(EstadoCompra.RESERVADA)
                .valorTotal(total)
                .fechaLimite(LocalDateTime.now().plusHours(configuracion.getHorasExpiracionReserva()))
                .metodoPago(metodo)
                .build();

        List<Boleta> boletasReservadas = zona.reservarBoletas(cantidad, compra);
        compra.setBoletas(boletasReservadas);
        comprador.agregarCompra(compra);

        compraRepository.save(compra);
        compradorRepository.save(comprador);
        zonaRepository.save(zona);

        return idCompra;
    }

    @Transactional
    public boolean registrarPago(String idCompra, double monto) {
        Optional<Compra> opt = compraRepository.findById(idCompra);
        if (opt.isEmpty()) return false;

        Compra compra = opt.get();
        if (compra.getEstado() != EstadoCompra.RESERVADA) return false;

        Pago pago = Pago.builder()
                .metodoPago(compra.getMetodoPago())
                .monto(monto)
                .fechaPago(LocalDateTime.now())
                .build();

        compra.registrarPago(pago);
        compraRepository.save(compra);
        return true;
    }

    public List<Compra> listarComprasPorUsuario(String cedula) {
        return compraRepository.findByCompradorCedula(cedula);
    }

    public List<String> listarEventosDisponibles() {
        List<String> result = new ArrayList<>();
        for (Evento e : eventoRepository.findAll()) {
            result.add(e.getNombre() + " | " + e.getFecha() + " | " + e.getLugar());
        }
        return result;
    }

    public Evento buscarEvento(String nombre) {
        return eventoRepository.findByNombreIgnoreCase(nombre).orElse(null);
    }

    public List<Evento> getEventos() {
        return eventoRepository.findAll();
    }

    public Optional<Comprador> getComprador(String cedula) {
        return compradorRepository.findByCedula(cedula);
    }
}
