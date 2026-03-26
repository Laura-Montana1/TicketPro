package com.ticketpro.configuracion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Configuracion {

    public static final String ARCHIVO = "config.properties";

    @Value("${reserva.horas.expiracion:48}")
    private int horasExpiracionReserva;

    public int getHorasExpiracionReserva() {
        return horasExpiracionReserva;
    }
}
