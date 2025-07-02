package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.Carrito;
import com.example.nextgearsb.model.Usuario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Long> {


    // Buscar carrito por usuario
    Optional<Carrito> findByUsuario(Usuario usuario);

    // Traer carrito con productos asociados
    @EntityGraph(attributePaths = "carritoProductos.producto")
    Optional<Carrito> findWithProductosByUsuario(Usuario usuario);
}



