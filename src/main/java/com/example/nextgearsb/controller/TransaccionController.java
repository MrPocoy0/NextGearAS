package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.Transaccion;
import com.example.nextgearsb.service.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

    @PostMapping
    public ResponseEntity<Transaccion> createTransaccion(@RequestBody Transaccion transaccion) {
        Transaccion createdTransaccion = transaccionService.save(transaccion);
        return ResponseEntity.ok(createdTransaccion);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaccion> getTransaccionById(@PathVariable Long id) {
        Optional<Transaccion> transaccion = transaccionService.findById(id);
        return transaccion.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Transaccion>> getTransaccionesByEstado(@PathVariable Transaccion.EstadoTransaccion estado) {
        List<Transaccion> transacciones = transaccionService.findByEstado(estado);
        return ResponseEntity.ok(transacciones);
    }

    @GetMapping("/fecha")
    public ResponseEntity<List<Transaccion>> getTransaccionesByFecha(@RequestParam LocalDateTime inicio, @RequestParam LocalDateTime fin) {
        List<Transaccion> transacciones = transaccionService.findByFechaTransaccionBetween(inicio, fin);
        return ResponseEntity.ok(transacciones);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaccion(@PathVariable Long id) {
        transaccionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}