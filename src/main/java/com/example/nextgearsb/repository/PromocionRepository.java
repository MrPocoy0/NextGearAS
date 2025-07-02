package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromocionRepository extends JpaRepository<Promocion, Long> {
    // Ejemplo de método personalizado:
    // List<Promocion> findByActivoTrue();
}
