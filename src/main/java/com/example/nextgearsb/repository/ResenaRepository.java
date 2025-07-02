package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.Resena;
import com.example.nextgearsb.model.Producto;
import com.example.nextgearsb.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResenaRepository extends JpaRepository<Resena, Long> {
    List<Resena> findByProducto(Producto producto);
    List<Resena> findByUsuario(Usuario usuario);
    Optional<Resena> findByProductoAndUsuario(Producto producto, Usuario usuario);

    @Query("SELECT AVG(r.puntuacion) FROM Resena r WHERE r.producto.id = :productoId")
    Double findAverageRatingByProductoId(Long productoId);
}

