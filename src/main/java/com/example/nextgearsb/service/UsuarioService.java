package com.example.nextgearsb.service;

import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.model.Perfil;
import com.example.nextgearsb.repository.UsuarioRepository;
import com.example.nextgearsb.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PerfilRepository perfilRepository;

    // Método para guardar un usuario con su perfil asociado
    @Transactional
    public Usuario saveUsuarioConPerfil(Usuario usuario, Perfil perfil) {
        // Guardar primero al usuario
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // Si no se proporciona un perfil, crear un perfil vacío
        if (perfil == null) {
            perfil = new Perfil();
            perfil.setTelefono("");   // Por defecto vacío
            perfil.setDireccion(""); // Por defecto vacío
            perfil.setCiudad("");    // Por defecto vacío
        }

        // Configurar el perfil con el usuario guardado
        perfil.setUsuario(usuarioGuardado);

        // Guardar el perfil asociado al usuario
        perfilRepository.save(perfil);

        return usuarioGuardado;
    }

    // Método para guardar un usuario (sin crear perfil)
    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    // Método para obtener un usuario por ID
    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    // Método para obtener un usuario por correo electrónico
    public Optional<Usuario> findByCorreoElectronico(String correoElectronico) {
        return usuarioRepository.findByCorreoElectronico(correoElectronico);
    }

    // Método para verificar si existe un usuario con el correo electrónico
    public boolean existsByCorreoElectronico(String correoElectronico) {
        return usuarioRepository.existsByCorreoElectronico(correoElectronico);
    }

    // Método para eliminar un usuario
    public void delete(Long id) {
        usuarioRepository.deleteById(id);
    }

}