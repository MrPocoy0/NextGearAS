package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.Perfil;
import com.example.nextgearsb.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {
    Optional<Perfil> findByUsuario(Usuario usuario);
    Optional<Perfil> findByUsuarioId(Long usuarioId);
    //boolean existsByCorreoUniversitario(String correoUniversitario);
}
