package com.ticketpro.repository;

import com.ticketpro.dto.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CompraRepository extends JpaRepository<Compra, String> {
    List<Compra> findByCompradorCedula(String cedula);
}
