package com.example.nextgearsb.service;

import com.example.nextgearsb.model.Categoria;
import com.example.nextgearsb.model.Producto;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.repository.CategoriaRepository;
import com.example.nextgearsb.repository.ProductoRepository;
import com.example.nextgearsb.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private CloudinaryService cloudinaryService;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }
    // Java
    public Producto crearProducto(
            String nombre,
            String descripcion,
            Double precio,
            Integer stock,
            Producto.CondicionProducto condicion,
            Producto.EstadoProducto estado,
            MultipartFile imagen,
            Long categoriaId,
            Long vendedorId
    ) throws Exception {
        String urlImagen = cloudinaryService.subirImagen(imagen);

        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCondicion(condicion);
        if (estado == null) {
            estado = Producto.EstadoProducto.PENDIENTE;
        }
        producto.setEstado(estado);
        producto.setFechaPublicacion(LocalDateTime.now());
        producto.setImagen(urlImagen);

        // Buscar y asignar categoría y vendedor
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new Exception("Categoría no encontrada"));
        Usuario vendedor = usuarioRepository.findById(vendedorId)
                .orElseThrow(() -> new Exception("Usuario no encontrado"));

        producto.setCategoria(categoria);
        producto.setVendedor(vendedor);

        return productoRepository.save(producto);
    }
    public Optional<Producto> findById(Long id) {
        return productoRepository.findById(id);
    }

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public List<Producto> findByEstado(Producto.EstadoProducto estado) {
        return productoRepository.findByEstado(estado);
    }

    public Page<Producto> findByKeyword(String keyword, Pageable pageable) {
        return productoRepository.findByKeyword(keyword, pageable);
    }

    public void delete(Long id) {
        productoRepository.deleteById(id);
    }

    // Nuevo método paginado
    public Page<Producto> findAll(Pageable pageable) {
        return productoRepository.findAll(pageable);
    }

    public void aprobarProducto(Long id) throws Exception {
        Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new Exception("Producto no encontrado"));
        producto.setEstado(Producto.EstadoProducto.APROBADO);
        producto.setFechaAprobacion(LocalDateTime.now());
        productoRepository.save(producto);
    }

    public void rechazarProducto(Long id) throws Exception {
        Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new Exception("Producto no encontrado"));
        producto.setEstado(Producto.EstadoProducto.RECHAZADO);
        productoRepository.save(producto);
    }

    public Page<Producto> findPublicados(Pageable pageable) {
        // Solo productos con fechaAprobacion no nula
        return productoRepository.findByFechaAprobacionIsNotNull(pageable);
        // O si quieres filtrar por estado también:
        // return productoRepository.findByEstadoAndFechaAprobacionIsNotNull(Producto.EstadoProducto.APROBADO, pageable);
    }



}
