package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.EstadisticaVenta;
import com.example.nextgearsb.service.EstadisticaVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estadisticas-venta")
public class EstadisticaVentaController {

    @Autowired
    private EstadisticaVentaService estadisticaVentaService;

    @PostMapping
    public ResponseEntity<EstadisticaVenta> createEstadisticaVenta(@RequestBody EstadisticaVenta estadisticaVenta) {
        EstadisticaVenta createdEstadistica = estadisticaVentaService.save(estadisticaVenta);
        return ResponseEntity.ok(createdEstadistica);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadisticaVenta> getEstadisticaVentaById(@PathVariable Long id) {
        Optional<EstadisticaVenta> estadisticaVenta = estadisticaVentaService.findById(id);
        return estadisticaVenta.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<EstadisticaVenta> getEstadisticaByFecha(@PathVariable LocalDate fecha) {
        Optional<EstadisticaVenta> estadisticaVenta = estadisticaVentaService.findByFecha(fecha);
        return estadisticaVenta.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/fechas")
    public ResponseEntity<List<EstadisticaVenta>> getEstadisticasByFechaRange(@RequestParam LocalDate inicio, @RequestParam LocalDate fin) {
        List<EstadisticaVenta> estadisticas = estadisticaVentaService.findByFechaBetween(inicio, fin);
        return ResponseEntity.ok(estadisticas);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstadisticaVenta(@PathVariable Long id) {
        estadisticaVentaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
