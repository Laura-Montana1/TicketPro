package com.ticketpro.repository;

import com.ticketpro.dto.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    Optional<Evento> findByNombreIgnoreCase(String nombre);
    List<Evento> findAll();
}
