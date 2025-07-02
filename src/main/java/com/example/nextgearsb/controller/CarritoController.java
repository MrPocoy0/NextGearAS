package com.example.nextgearsb.controller;

import com.example.nextgearsb.dto.ProductoCarritoDTO;
import com.example.nextgearsb.model.Carrito;
import com.example.nextgearsb.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carritos")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    // Nuevo DTO para la petición
    public static class CarritoRequest {
        private Long usuarioId;
        private List<ProductoCarritoDTO> productos;

        public Long getUsuarioId() { return usuarioId; }
        public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
        public List<ProductoCarritoDTO> getProductos() { return productos; }
        public void setProductos(List<ProductoCarritoDTO> productos) { this.productos = productos; }
    }

    // Java
    @PostMapping
    public ResponseEntity<Carrito> actualizarCarrito(@RequestBody CarritoRequest request) {
        System.out.println("[CarritoController] usuarioId: " + request.getUsuarioId());
        if (request.getProductos() != null) {
            for (ProductoCarritoDTO dto : request.getProductos()) {
                System.out.println("[CarritoController] Recibido productoId: " + dto.getProductoId() + ", cantidad: " + dto.getCantidad());
            }
        } else {
            System.out.println("[CarritoController] Lista de productos es null");
        }
        Carrito carrito = carritoService.actualizarProductosCarrito(request.getUsuarioId(), request.getProductos());
        return ResponseEntity.ok(carrito);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carrito> findById(@PathVariable Long id) {
        return carritoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Carrito> findWithProductosByUsuarioId(@PathVariable Long usuarioId) {
        return carritoService.findWithProductosByUsuarioId(usuarioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carritoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}