package com.example.nextgearsb.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "carrito")
public class Carrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @Column(name = "cantidad")
    private int cantidad;

    @OneToMany(mappedBy = "carrito", cascade = CascadeType.ALL, orphanRemoval = true)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private List<CarritoProducto> carritoProductos = new ArrayList<>();

    @Column(name = "descuento")
    private boolean descuento;

    @Column(name = "cant_desc")
    private Double cantDesc; // porcentaje, ej: 10.0 para 10%

    public Carrito() {
    }

    public Carrito(Long id, Usuario usuario, LocalDateTime fechaCreacion, LocalDateTime fechaActualizacion, int cantidad, List<CarritoProducto> carritoProductos, boolean descuento, Double cantDesc) {
        this.id = id;
        this.usuario = usuario;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.cantidad = cantidad;
        this.carritoProductos = carritoProductos;
        this.descuento = descuento;
        this.cantDesc = cantDesc;
    }

    public double calcularTotal() {
        double total = carritoProductos.stream()
                .mapToDouble(cp -> cp.getProducto().getPrecio() * cp.getCantidad())
                .sum();
        if (descuento && cantDesc != null && cantDesc > 0) {
            total = total - (total * (cantDesc / 100.0));
        }
        return total;
    }

    public List<CarritoProducto> getCarritoProductos() {
        return carritoProductos;
    }

    public void setCarritoProductos(List<CarritoProducto> carritoProductos) {
        this.carritoProductos = carritoProductos;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public boolean isDescuento() {
        return descuento;
    }

    public void setDescuento(boolean descuento) {
        this.descuento = descuento;
    }

    public Double getCantDesc() {
        return cantDesc;
    }

    public void setCantDesc(Double cantDesc) {
        this.cantDesc = cantDesc;
    }
}
