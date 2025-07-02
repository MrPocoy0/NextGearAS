package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.Perfil;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.service.PerfilService;
import com.example.nextgearsb.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/perfiles")
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Perfil> createPerfil(@RequestBody Perfil perfil) {
        Perfil createdPerfil = perfilService.save(perfil);
        return ResponseEntity.ok(createdPerfil);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Perfil> getPerfilById(@PathVariable Long id) {
        Optional<Perfil> perfil = perfilService.findById(id);
        return perfil.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Método para obtener el perfil de un usuario por ID de usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Perfil> getPerfilByUsuarioId(@PathVariable Long usuarioId) {
        // Primero verificamos que exista el usuario
        Optional<Usuario> usuarioOpt = usuarioService.findById(usuarioId);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Buscamos el perfil asociado al usuario
        Optional<Perfil> perfil = perfilService.findByUsuario(usuarioOpt.get());
        return perfil.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Método para actualizar el perfil de un usuario
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePerfil(@PathVariable Long id, @RequestBody Perfil perfilActualizado) {
        Optional<Perfil> perfilOptional = perfilService.findById(id);

        if (perfilOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Perfil perfilExistente = perfilOptional.get();

        // Actualizar campos (manteniendo la referencia al usuario)
        perfilExistente.setTelefono(perfilActualizado.getTelefono());
        perfilExistente.setDireccion(perfilActualizado.getDireccion());
        perfilExistente.setCiudad(perfilActualizado.getCiudad());
        //perfilExistente.setCodigoPostal(perfilActualizado.getCodigoPostal());
        //perfilExistente.setPais(perfilActualizado.getPais());
        //perfilExistente.setCorreoUniversitario(perfilActualizado.getCorreoUniversitario());

        Perfil perfilActualizadoFinal = perfilService.save(perfilExistente);
        return ResponseEntity.ok(perfilActualizadoFinal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerfil(@PathVariable Long id) {
        perfilService.delete(id);
        return ResponseEntity.noContent().build();
    }
}