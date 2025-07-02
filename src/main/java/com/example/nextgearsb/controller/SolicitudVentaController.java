package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.SolicitudVenta;
import com.example.nextgearsb.service.SolicitudVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/solicitudes-venta")
public class SolicitudVentaController {

    @Autowired
    private SolicitudVentaService solicitudVentaService;

    @PostMapping
    public ResponseEntity<SolicitudVenta> createSolicitudVenta(@RequestBody SolicitudVenta solicitudVenta) {
        SolicitudVenta createdSolicitud = solicitudVentaService.save(solicitudVenta);
        return ResponseEntity.ok(createdSolicitud);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudVenta> getSolicitudVentaById(@PathVariable Long id) {
        Optional<SolicitudVenta> solicitudVenta = solicitudVentaService.findById(id);
        return solicitudVenta.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /*@GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<SolicitudVenta>> getSolicitudesByUsuario(@PathVariable Long usuarioId) {
        List<SolicitudVenta> solicitudes = solicitudVentaService.findByUsuario(usuarioId);
        return ResponseEntity.ok(solicitudes);
    }*/

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<SolicitudVenta>> getSolicitudesByEstado(@PathVariable SolicitudVenta.EstadoSolicitud estado) {
        List<SolicitudVenta> solicitudes = solicitudVentaService.findByEstado(estado);
        return ResponseEntity.ok(solicitudes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolicitudVenta(@PathVariable Long id) {
        solicitudVentaService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
