// src/main/java/com/example/nextgearsb/repository/CarritoProductoRepository.java
package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.CarritoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarritoProductoRepository extends JpaRepository<CarritoProducto, Long> {
}