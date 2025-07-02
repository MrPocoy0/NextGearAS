package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.EstadisticaVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EstadisticaVentaRepository extends JpaRepository<EstadisticaVenta, Long> {
    Optional<EstadisticaVenta> findByFecha(LocalDate fecha);
    List<EstadisticaVenta> findByFechaBetween(LocalDate inicio, LocalDate fin);
}
