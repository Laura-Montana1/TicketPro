package com.ticketpro.logic;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(SistemaEventos sistema) {
        return args -> {
            sistema.crearEvento(
                "Concierto de Salsa",
                LocalDate.of(2026, 6, 13),
                LocalTime.of(20, 0),
                "Movistar Arena",
                "Aguila",
                500, 100, 50
            );
            sistema.crearEvento(
                "Festival Electronico",
                LocalDate.of(2026, 2, 5),
                LocalTime.of(18, 0),
                "Parque Simon Bolivar",
                "Red Bull",
                0, 0, 0
            );
            sistema.crearEvento(
                "Rock al Parque",
                LocalDate.of(2026, 8, 20),
                LocalTime.of(14, 0),
                "Parque Metropolitano",
                "Postobón",
                300, 200, 100
            );
        };
    }
}
