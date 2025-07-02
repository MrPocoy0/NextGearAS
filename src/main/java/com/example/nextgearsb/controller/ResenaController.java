package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.Resena;
import com.example.nextgearsb.service.ResenaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/resenas")
public class ResenaController {

    @Autowired
    private ResenaService resenaService;

    @PostMapping
    public ResponseEntity<Resena> createResena(@RequestBody Resena resena) {
        Resena createdResena = resenaService.save(resena);
        return ResponseEntity.ok(createdResena);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resena> getResenaById(@PathVariable Long id) {
        Optional<Resena> resena = resenaService.findById(id);
        return resena.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /*@GetMapping("/producto/{productoId}")
    public ResponseEntity<List<Resena>> getResenasByProducto(@PathVariable Long productoId) {
        List<Resena> resenas = resenaService.findByProducto(productoId);
        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Resena>> getResenasByUsuario(@PathVariable Long usuarioId) {
        List<Resena> resenas = resenaService.findByUsuario(usuarioId);
        return ResponseEntity.ok(resenas);
    }*/

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResena(@PathVariable Long id) {
        resenaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
