package com.example.nextgearsb.service;

import com.example.nextgearsb.model.MetodoPago;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.repository.MetodoPagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MetodoPagoService {

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    public MetodoPago save(MetodoPago metodoPago) {
        return metodoPagoRepository.save(metodoPago);
    }

    public Optional<MetodoPago> findById(Long id) {
        return metodoPagoRepository.findById(id);
    }

    public List<MetodoPago> findByUsuario(Usuario usuario) {
        return metodoPagoRepository.findByUsuario(usuario);
    }

    public void delete(Long id) {
        metodoPagoRepository.deleteById(id);
    }
}
