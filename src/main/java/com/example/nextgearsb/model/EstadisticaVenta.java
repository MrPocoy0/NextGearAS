package com.example.nextgearsb.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.persistence.Entity;

@Entity
@Table(name = "estadistica_venta")
public class EstadisticaVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "total_ventas", nullable = false)
    private Double totalVentas;

    @Column(name = "productos_vendidos", nullable = false)
    private Integer productosVendidos;

    @Column(name = "pedidos_completados", nullable = false)
    private Integer pedidosCompletados;

    @Column(name = "clientes_unicos", nullable = false)
    private Integer clientesUnicos;

    @ManyToOne
    @JoinColumn(name = "id_producto_top")
    private Producto productoTop;

    @Column(name = "cantidad_producto_top")
    private Integer cantidadProductoTop;

    @ManyToOne
    @JoinColumn(name = "id_categoria_top")
    private Categoria categoriaTop;

    @Column(name = "ventas_categoria_top")
    private Double ventasCategoriaTop;

    @ManyToOne
    @JoinColumn(name = "id_vendedor_top")
    private Usuario vendedorTop;

    @Column(name = "ventas_vendedor_top")
    private Double ventasVendedorTop;

    // Constructor vacío
    public EstadisticaVenta() {}


    public EstadisticaVenta(Long id, LocalDate fecha, Integer productosVendidos, Double totalVentas, Integer pedidosCompletados, Integer clientesUnicos, Producto productoTop, Integer cantidadProductoTop, Categoria categoriaTop, Double ventasCategoriaTop, Usuario vendedorTop, Double ventasVendedorTop) {
        this.id = id;
        this.fecha = fecha;
        this.productosVendidos = productosVendidos;
        this.totalVentas = totalVentas;
        this.pedidosCompletados = pedidosCompletados;
        this.clientesUnicos = clientesUnicos;
        this.productoTop = productoTop;
        this.cantidadProductoTop = cantidadProductoTop;
        this.categoriaTop = categoriaTop;
        this.ventasCategoriaTop = ventasCategoriaTop;
        this.vendedorTop = vendedorTop;
        this.ventasVendedorTop = ventasVendedorTop;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getTotalVentas() {
        return totalVentas;
    }

    public void setTotalVentas(Double totalVentas) {
        this.totalVentas = totalVentas;
    }

    public Integer getProductosVendidos() {
        return productosVendidos;
    }

    public void setProductosVendidos(Integer productosVendidos) {
        this.productosVendidos = productosVendidos;
    }

    public Integer getPedidosCompletados() {
        return pedidosCompletados;
    }

    public void setPedidosCompletados(Integer pedidosCompletados) {
        this.pedidosCompletados = pedidosCompletados;
    }

    public Integer getClientesUnicos() {
        return clientesUnicos;
    }

    public void setClientesUnicos(Integer clientesUnicos) {
        this.clientesUnicos = clientesUnicos;
    }

    public Producto getProductoTop() {
        return productoTop;
    }

    public void setProductoTop(Producto productoTop) {
        this.productoTop = productoTop;
    }

    public Integer getCantidadProductoTop() {
        return cantidadProductoTop;
    }

    public void setCantidadProductoTop(Integer cantidadProductoTop) {
        this.cantidadProductoTop = cantidadProductoTop;
    }

    public Categoria getCategoriaTop() {
        return categoriaTop;
    }

    public void setCategoriaTop(Categoria categoriaTop) {
        this.categoriaTop = categoriaTop;
    }

    public Double getVentasCategoriaTop() {
        return ventasCategoriaTop;
    }

    public void setVentasCategoriaTop(Double ventasCategoriaTop) {
        this.ventasCategoriaTop = ventasCategoriaTop;
    }

    public Usuario getVendedorTop() {
        return vendedorTop;
    }

    public void setVendedorTop(Usuario vendedorTop) {
        this.vendedorTop = vendedorTop;
    }

    public Double getVentasVendedorTop() {
        return ventasVendedorTop;
    }

    public void setVentasVendedorTop(Double ventasVendedorTop) {
        this.ventasVendedorTop = ventasVendedorTop;
    }
}
