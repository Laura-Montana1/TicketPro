package com.ticketpro.repository;

import com.ticketpro.dto.Comprador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CompradorRepository extends JpaRepository<Comprador, String> {
    Optional<Comprador> findByCedula(String cedula);
}
