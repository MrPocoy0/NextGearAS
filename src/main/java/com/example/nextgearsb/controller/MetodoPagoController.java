package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.MetodoPago;
import com.example.nextgearsb.service.MetodoPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/metodos-pago")
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;

    @PostMapping
    public ResponseEntity<MetodoPago> createMetodoPago(@RequestBody MetodoPago metodoPago) {
        MetodoPago createdMetodoPago = metodoPagoService.save(metodoPago);
        return ResponseEntity.ok(createdMetodoPago);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetodoPago> getMetodoPagoById(@PathVariable Long id) {
        Optional<MetodoPago> metodoPago = metodoPagoService.findById(id);
        return metodoPago.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /*@GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<MetodoPago>> getMetodosPagoByUsuario(@PathVariable Long usuarioId) {
        List<MetodoPago> metodosPago = metodoPagoService.findByUsuario(usuarioId);
        return ResponseEntity.ok(metodosPago);
    }*/

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMetodoPago(@PathVariable Long id) {
        metodoPagoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
