package com.example.nextgearsb.service;

import com.example.nextgearsb.dto.ProductoCarritoDTO;
import com.example.nextgearsb.model.Carrito;
import com.example.nextgearsb.model.CarritoProducto;
import com.example.nextgearsb.model.Producto;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.repository.CarritoProductoRepository;
import com.example.nextgearsb.repository.CarritoRepository;
import com.example.nextgearsb.repository.ProductoRepository;
import com.example.nextgearsb.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class CarritoService {

    @Autowired
    private CarritoRepository carritoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CarritoProductoRepository carritoProductoRepository;

    public Carrito save(Carrito carrito) {
        return carritoRepository.save(carrito);
    }

    public Optional<Carrito> findById(Long id) {
        return carritoRepository.findById(id);
    }

    public Optional<Carrito> findByUsuario(Usuario usuario) {
        return carritoRepository.findByUsuario(usuario);
    }

    public Optional<Carrito> findWithProductosByUsuarioId(Long usuarioId) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isPresent()) {
            return carritoRepository.findByUsuario(usuarioOpt.get());
        }
        return Optional.empty();
    }

    public void delete(Long id) {
        carritoRepository.deleteById(id);
    }

    public Carrito actualizarProductosCarrito(Long usuarioId, List<ProductoCarritoDTO> productosDTO) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        Carrito carrito = carritoRepository.findByUsuario(usuario)
                .orElseGet(() -> {
                    Carrito nuevo = new Carrito();
                    nuevo.setUsuario(usuario);
                    nuevo.setFechaCreacion(LocalDateTime.now());
                    return nuevo;
                });

        carrito.getCarritoProductos().clear();

        int cantidadTotal = 0;
        List<CarritoProducto> nuevos = new ArrayList<>();
        for (ProductoCarritoDTO dto : productosDTO) {
            System.out.println("Recibido productoId: " + dto.getProductoId() + ", cantidad: " + dto.getCantidad());
            if (dto.getProductoId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El productoId no puede ser null");
            }
            Producto producto = productoRepository.findById(dto.getProductoId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
            CarritoProducto cp = new CarritoProducto();
            cp.setCarrito(carrito); // <-- Asegúrate de setear el carrito aquí
            cp.setProducto(producto);
            cp.setCantidad(dto.getCantidad());
            nuevos.add(cp);
            cantidadTotal += dto.getCantidad();
        }
        // ...
        carrito.getCarritoProductos().clear();
        carrito.getCarritoProductos().addAll(nuevos);
        carrito.setCantidad(cantidadTotal); // <-- Agrega esta línea
        carrito.setFechaActualizacion(LocalDateTime.now());
        return carritoRepository.save(carrito);
    }
}