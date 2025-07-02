package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.Pedido;
import com.example.nextgearsb.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByUsuario(Usuario usuario);
    List<Pedido> findByUsuarioOrderByFechaPedidoDesc(Usuario usuario);
    Page<Pedido> findByUsuario(Usuario usuario, Pageable pageable);
    List<Pedido> findByEstado(Pedido.EstadoPedido estado);
    List<Pedido> findByFechaPedidoBetween(LocalDateTime inicio, LocalDateTime fin);
}