package com.example.nextgearsb.repository;

import com.example.nextgearsb.model.Producto;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.model.Categoria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByEstado(Producto.EstadoProducto estado);
    List<Producto> findByVendedor(Usuario vendedor);
    List<Producto> findByCategoria(Categoria categoria);

    // Búsqueda por nombre o descripción
    @Query("SELECT p FROM Producto p WHERE p.estado = 'APROBADO' AND (LOWER(p.nombre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Producto> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    // Filtrado por precio
    Page<Producto> findByEstadoAndPrecioBetween(Producto.EstadoProducto estado, Double minPrecio, Double maxPrecio, Pageable pageable);

    // Filtrado por categoría
    Page<Producto> findByCategoriaAndEstado(Categoria categoria, Producto.EstadoProducto estado, Pageable pageable);

    // Productos pendientes de aprobación
    List<Producto> findByEstadoOrderByFechaPublicacion(Producto.EstadoProducto estado);

    Page<Producto> findByFechaAprobacionIsNotNull(Pageable pageable);

}
