package com.example.nextgearsb.controller;

import com.example.nextgearsb.model.Producto;
import com.example.nextgearsb.service.CloudinaryService;
import com.example.nextgearsb.service.ProductoService;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private CloudinaryService cloudinaryService;

    @PostMapping
    public ResponseEntity<?> crearProducto(
        @RequestParam("nombre") String nombre,
        @RequestParam("descripcion") String descripcion,
        @RequestParam("precio") Double precio,
        @RequestParam("stock") Integer stock,
        @RequestParam("condicion") Producto.CondicionProducto condicion,
        @RequestParam("estado") Producto.EstadoProducto estado,
        @RequestParam("imagen") MultipartFile imagen,
        @RequestParam("categoriaId") Long categoriaId,
        @RequestParam("vendedorId") Long vendedorId
    ) {
        try {
            Producto nuevoProducto = productoService.crearProducto(
                nombre,
                descripcion,
                precio,
                stock,
                condicion,
                estado,
                imagen,
                categoriaId,
                vendedorId
            );
            return ResponseEntity.ok(nuevoProducto);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Error al crear producto: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
        Optional<Producto> producto = productoService.findById(id);
        return producto
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // --- CAMBIO AQUÍ: método paginado ---
    @GetMapping
    public ResponseEntity<Page<Producto>> getAllProductos(Pageable pageable) {
        Page<Producto> productos = productoService.findPublicados(pageable);
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<?> getProductosByEstado(
        @PathVariable Producto.EstadoProducto estado
    ) {
        return ResponseEntity.ok(productoService.findByEstado(estado));
    }

    @GetMapping("/sugerencias")
    public ResponseEntity<List<Map<String, Object>>> sugerencias(
        @RequestParam String keyword
    ) {
        List<Producto> productos = productoService
            .findByKeyword(keyword, PageRequest.of(0, 5))
            .getContent();
        List<Map<String, Object>> sugerencias = productos
            .stream()
            .map(p -> {
                Map<String, Object> map = new java.util.HashMap<>();
                map.put("id", p.getId());
                map.put("nombre", p.getNombre());
                map.put("imagen", p.getImagen());
                return map;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(sugerencias);
    }

    @GetMapping("/buscar")
    public ResponseEntity<Page<Producto>> searchProductos(
        @RequestParam String keyword,
        Pageable pageable
    ) {
        Page<Producto> productos = productoService.findByKeyword(
            keyword,
            pageable
        );
        return ResponseEntity.ok(productos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        productoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/aprobar")
    public ResponseEntity<?> aprobarProducto(@PathVariable Long id) {
        try {
            productoService.aprobarProducto(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/rechazar")
    public ResponseEntity<?> rechazarProducto(@PathVariable Long id) {
        try {
            productoService.rechazarProducto(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
