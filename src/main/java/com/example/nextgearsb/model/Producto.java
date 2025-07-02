package com.example.nextgearsb.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false)
    private Double precio;

    @Column(nullable = false)
    private String imagen;

    @Enumerated(EnumType.STRING)
    private EstadoProducto estado;

    private Integer stock;

    @Enumerated(EnumType.STRING)
    private CondicionProducto condicion;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "vendedor_id")
    private Usuario vendedor;

    @Column(name = "fecha_publicacion")
    private LocalDateTime fechaPublicacion;

    @Column(name = "fecha_aprobacion")
    private LocalDateTime fechaAprobacion;

    // src/main/java/com/example/nextgearsb/model/Producto.java
    @OneToMany(mappedBy = "producto")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<CarritoProducto> carritoProductos;

    @OneToMany(mappedBy = "producto")
    private List<DetallePedido> detalles;


    // Enums
    public enum EstadoProducto {
        PENDIENTE, APROBADO, RECHAZADO, ACTIVO, VENDIDO
    }

    public enum CondicionProducto {
        NUEVO, USADO, REACONDICIONADO
    }

    public Producto() {
    }

    public Producto(Long id, String nombre, String descripcion, Double precio, String imagen, EstadoProducto estado, CondicionProducto condicion, Integer stock, Categoria categoria, Usuario vendedor, LocalDateTime fechaPublicacion, LocalDateTime fechaAprobacion, List<CarritoProducto> carritoProductos, List<DetallePedido> detalles) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagen = imagen;
        this.estado = estado;
        this.condicion = condicion;
        this.stock = stock;
        this.categoria = categoria;
        this.vendedor = vendedor;
        this.fechaPublicacion = fechaPublicacion;
        this.fechaAprobacion = fechaAprobacion;
        this.carritoProductos = carritoProductos;
        this.detalles = detalles;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    public List<CarritoProducto> getCarritoProductos() {
        return carritoProductos;
    }

    public void setCarritoProductos(List<CarritoProducto> carritoProductos) {
        this.carritoProductos = carritoProductos;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public EstadoProducto getEstado() {
        return estado;
    }

    public void setEstado(EstadoProducto estado) {
        this.estado = estado;
    }

    public Integer getStock() {
        return stock;
    }


    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public CondicionProducto getCondicion() {
        return condicion;
    }

    public void setCondicion(CondicionProducto condicion) {
        this.condicion = condicion;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Usuario getVendedor() {
        return vendedor;
    }

    public void setVendedor(Usuario vendedor) {
        this.vendedor = vendedor;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDateTime fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public LocalDateTime getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(LocalDateTime fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }
}