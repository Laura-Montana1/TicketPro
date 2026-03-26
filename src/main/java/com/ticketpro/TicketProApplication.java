package com.ticketpro;

import com.ticketpro.gui.Main;
import com.ticketpro.logic.SistemaEventos;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TicketProApplication {

    public static void main(String[] args) {
        // Evitar que Spring Boot intente iniciar un servidor web
        System.setProperty("java.awt.headless", "false");

        ApplicationContext ctx = SpringApplication.run(TicketProApplication.class, args);

        SistemaEventos sistema = ctx.getBean(SistemaEventos.class);
        Main mainFrame = new Main(sistema);
        mainFrame.iniciar();
    }
}
