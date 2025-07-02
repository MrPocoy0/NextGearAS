package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.SolicitudVenta;
import com.example.nextgearsb.model.Producto;
import com.example.nextgearsb.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SolicitudVentaRepository extends JpaRepository<SolicitudVenta, Long> {
    List<SolicitudVenta> findByUsuario(Usuario usuario);
    List<SolicitudVenta> findByEstado(SolicitudVenta.EstadoSolicitud estado);
    Optional<SolicitudVenta> findByProducto(Producto producto);
}
