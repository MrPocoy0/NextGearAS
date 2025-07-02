package com.example.nextgearsb.service;

import com.example.nextgearsb.model.Perfil;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository perfilRepository;

    public Perfil save(Perfil perfil) {
        return perfilRepository.save(perfil);
    }

    public Optional<Perfil> findById(Long id) {
        return perfilRepository.findById(id);
    }

    public Optional<Perfil> findByUsuario(Usuario usuario) {
        return perfilRepository.findByUsuario(usuario);
    }

    public Optional<Perfil> findByUsuarioId(Long usuarioId) {
        return perfilRepository.findByUsuarioId(usuarioId);
    }

    //public boolean existsByCorreoUniversitario(String correoUniversitario) {
      //  return perfilRepository.existsByCorreoUniversitario(correoUniversitario);
    //}

    public void delete(Long id) {
        perfilRepository.deleteById(id);
    }
}