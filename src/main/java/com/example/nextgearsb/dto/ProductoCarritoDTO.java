package com.example.nextgearsb.dto;

public class ProductoCarritoDTO {

        private Long productoId;
        private Integer cantidad;

        public ProductoCarritoDTO() {
        }

        public ProductoCarritoDTO(Long productoId, Integer cantidad) {
            this.productoId = productoId;
            this.cantidad = cantidad;
        }

        public Long getProductoId() {
            return productoId;
        }

        public void setProductoId(Long productoId) {
            this.productoId = productoId;
        }

        public Integer getCantidad() {
            return cantidad;
        }

        public void setCantidad(Integer cantidad) {
            this.cantidad = cantidad;
        }
}
