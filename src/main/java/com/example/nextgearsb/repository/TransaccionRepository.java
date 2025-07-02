package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.Transaccion;
import com.example.nextgearsb.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
    Optional<Transaccion> findByPedido(Pedido pedido);
    List<Transaccion> findByEstado(Transaccion.EstadoTransaccion estado);
    List<Transaccion> findByFechaTransaccionBetween(LocalDateTime inicio, LocalDateTime fin);
}
