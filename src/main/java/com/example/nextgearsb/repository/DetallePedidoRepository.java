package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.DetallePedido;
import com.example.nextgearsb.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {
    List<DetallePedido> findByPedido(Pedido pedido);

    // Buscar detalles por el vendedor del producto
    @Query("SELECT d FROM DetallePedido d WHERE d.producto.vendedor.id = :vendedorId")
    List<DetallePedido> findByProductoVendedorId(Long vendedorId);
}
