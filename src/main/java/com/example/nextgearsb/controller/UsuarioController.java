package com.example.nextgearsb.controller;

import com.example.nextgearsb.config.SecurityConfig;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private SecurityConfig securityConfig;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Metodo de validación de usuario con restricciones
    private String validarUsuario(Usuario usuario) {
        if (!usuario.getCorreoElectronico().endsWith(".com")) {
            return "El correo electrónico debe terminar en '.com'.";
        }
        String contrasena = usuario.getContrasena();
        if (contrasena.length() < 8 ||
                !(contrasena.contains("@") || contrasena.contains("_") || contrasena.contains("%"))) {
            return "La contraseña debe tener al menos 8 caracteres y contener al menos uno de los siguientes caracteres especiales: @, _ o %.";
        }
        return null;
    }

    // Endpoint para crear un nuevo usuario con perfil
    @PostMapping
    public ResponseEntity<?> createUsuario(@RequestBody Usuario usuario) {
        // Validar formato de fecha de nacimiento (dd-MM-yyyy)
        if (usuario.getFechaNac() == null ||
                usuario.getFechaNac().plusYears(18).isAfter(LocalDate.now())) {
            return ResponseEntity.badRequest().body("El usuario debe ser mayor o igual a 18 años.");
        }

        // Validar roles
        if (usuario.getRoles() == null || usuario.getRoles().isEmpty()) {
            usuario.setRoles(Set.of("CLIENTE"));
        } else {
            for (String rol : usuario.getRoles()) {
                if (!rol.equals("CLIENTE") && !rol.equals("ADMIN")) {
                    return ResponseEntity.badRequest().body("El rol debe ser 'CLIENTE' o 'ADMIN'.");
                }
            }
        }

        String error = validarUsuario(usuario);
        if (error != null) {
            return ResponseEntity.badRequest().body(error);
        }

        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        usuario.setFechaRegistro(LocalDateTime.now());
        Usuario usuarioGuardado = usuarioService.saveUsuarioConPerfil(usuario, null);

        String token = securityConfig.generateToken(
                usuarioGuardado.getCorreoElectronico(),
                usuarioGuardado.getRoles()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("usuario", usuarioGuardado, "token", token));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUsuario(@PathVariable Long id, @RequestBody Usuario usuarioActualizado) {
        Optional<Usuario> usuarioOptional = usuarioService.findById(id);

        if (usuarioOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Usuario usuarioExistente = usuarioOptional.get();

        // Actualizar nombre, apellido, género y fecha de nacimiento siempre
        usuarioExistente.setNombre(usuarioActualizado.getNombre());
        usuarioExistente.setApellido(usuarioActualizado.getApellido());
        usuarioExistente.setGenero(usuarioActualizado.getGenero());
        usuarioExistente.setFechaNac(usuarioActualizado.getFechaNac());

        // Si se envía un nuevo correo, validar y actualizar
        if (usuarioActualizado.getCorreoElectronico() != null &&
                !usuarioActualizado.getCorreoElectronico().isBlank() &&
                !usuarioActualizado.getCorreoElectronico().equals(usuarioExistente.getCorreoElectronico())) {

            Optional<Usuario> usuarioConCorreo = usuarioService.findByCorreoElectronico(usuarioActualizado.getCorreoElectronico());
            if (usuarioConCorreo.isPresent() && !usuarioConCorreo.get().getId().equals(id)) {
                return ResponseEntity.badRequest().body("El correo electrónico ya está registrado por otro usuario.");
            }
            if (!usuarioActualizado.getCorreoElectronico().endsWith(".com")) {
                return ResponseEntity.badRequest().body("El correo electrónico debe terminar en '.com'.");
            }
            usuarioExistente.setCorreoElectronico(usuarioActualizado.getCorreoElectronico());
        }

        // Si se envía una nueva contraseña, validar y actualizar
        if (usuarioActualizado.getContrasena() != null && !usuarioActualizado.getContrasena().isBlank()) {
            String contrasena = usuarioActualizado.getContrasena();
            if (contrasena.length() < 8 ||
                    !(contrasena.contains("@") || contrasena.contains("_") || contrasena.contains("%"))) {
                return ResponseEntity.badRequest().body("La contraseña debe tener al menos 8 caracteres y contener al menos uno de los siguientes caracteres especiales: @, _ o %.");
            }
            usuarioExistente.setContrasena(passwordEncoder.encode(contrasena));
        }

        Usuario usuarioActualizadoFinal = usuarioService.save(usuarioExistente);
        return ResponseEntity.ok(usuarioActualizadoFinal);
    }

    // Endpoint para obtener un usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioById(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioService.findById(id);
        return usuario.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Endpoint para obtener un usuario por correo electrónico
    @GetMapping("/correo/{correoElectronico}")
    public ResponseEntity<Usuario> getUsuarioByCorreo(@PathVariable String correoElectronico) {
        Optional<Usuario> usuario = usuarioService.findByCorreoElectronico(correoElectronico);
        return usuario.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> getAllUsuarios() {
        return ResponseEntity.ok(usuarioService.findAll());
    }

    // Endpoint para eliminar un usuario por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Endpoint de login para validar las credenciales del usuario
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario usuario) {
        Optional<Usuario> usuarioExistente = usuarioService.findByCorreoElectronico(usuario.getCorreoElectronico());

        if (usuarioExistente.isPresent() &&
                passwordEncoder.matches(usuario.getContrasena(), usuarioExistente.get().getContrasena())) {

            String token = securityConfig.generateToken(
                    usuarioExistente.get().getCorreoElectronico(),
                    usuarioExistente.get().getRoles()
            );
            return ResponseEntity.ok(Map.of("usuario", usuarioExistente.get(), "token", token));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
    }
}