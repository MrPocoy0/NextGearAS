package com.example.nextgearsb.service;

import com.example.nextgearsb.model.DetallePedido;
import com.example.nextgearsb.model.Pedido;
import com.example.nextgearsb.repository.DetallePedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePedidoService {

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    public DetallePedido save(DetallePedido detallePedido) {
        return detallePedidoRepository.save(detallePedido);
    }

    public List<DetallePedido> findByPedido(Pedido pedido) {
        return detallePedidoRepository.findByPedido(pedido);
    }

    public List<DetallePedido> findByVendedorId(Long vendedorId) {
        return detallePedidoRepository.findByProductoVendedorId(vendedorId);
    }

    public void delete(Long id) {
        detallePedidoRepository.deleteById(id);
    }
}
