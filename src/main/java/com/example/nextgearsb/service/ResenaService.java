package com.example.nextgearsb.service;


import com.example.nextgearsb.model.Producto;
import com.example.nextgearsb.model.Resena;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.repository.ResenaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResenaService {

    @Autowired
    private ResenaRepository resenaRepository;

    public Resena save(Resena resena) {
        return resenaRepository.save(resena);
    }

    public Optional<Resena> findById(Long id) {
        return resenaRepository.findById(id);
    }

    public List<Resena> findByProducto(Producto producto) {
        return resenaRepository.findByProducto(producto);
    }

    public List<Resena> findByUsuario(Usuario usuario) {
        return resenaRepository.findByUsuario(usuario);
    }

    public void delete(Long id) {
        resenaRepository.deleteById(id);
    }
}
