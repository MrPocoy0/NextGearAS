package com.example.nextgearsb.service;

import com.example.nextgearsb.model.Pedido;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public Pedido save(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public Optional<Pedido> findById(Long id) {
        return pedidoRepository.findById(id);
    }

    public List<Pedido> findByUsuario(Usuario usuario) {
        return pedidoRepository.findByUsuario(usuario);
    }

    public List<Pedido> findByEstado(Pedido.EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado);
    }

    public Page<Pedido> findByUsuario(Usuario usuario, Pageable pageable) {
        return pedidoRepository.findByUsuario(usuario, pageable);
    }

    public void delete(Long id) {
        pedidoRepository.deleteById(id);
    }
}
