package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.DetallePedido;
import com.example.nextgearsb.model.Pedido;
import com.example.nextgearsb.service.DetallePedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-pedido")
public class DetallePedidoController {

    @Autowired
    private DetallePedidoService detallePedidoService;

    @PostMapping
    public ResponseEntity<DetallePedido> createDetallePedido(@RequestBody DetallePedido detallePedido) {
        DetallePedido createdDetallePedido = detallePedidoService.save(detallePedido);
        return ResponseEntity.ok(createdDetallePedido);
    }

    @GetMapping("/pedido/{pedidoId}")
    public ResponseEntity<List<DetallePedido>> getDetallesByPedido(@PathVariable Long pedidoId) {
        Pedido pedido = new Pedido();
        pedido.setId(pedidoId);
        List<DetallePedido> detalles = detallePedidoService.findByPedido(pedido);
        return ResponseEntity.ok(detalles);
    }

    @GetMapping("/vendedor/{vendedorId}")
    public ResponseEntity<List<DetallePedido>> getDetallesByVendedor(@PathVariable Long vendedorId) {
        List<DetallePedido> detalles = detallePedidoService.findByVendedorId(vendedorId);
        return ResponseEntity.ok(detalles);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetallePedido(@PathVariable Long id) {
        detallePedidoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
