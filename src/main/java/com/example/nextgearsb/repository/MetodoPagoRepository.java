package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.MetodoPago;
import com.example.nextgearsb.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Long> {
    List<MetodoPago> findByUsuario(Usuario usuario);
    List<MetodoPago> findByUsuarioAndActivo(Usuario usuario, boolean activo);
    Optional<MetodoPago> findByUsuarioAndPredeterminado(Usuario usuario, boolean predeterminado);
}

