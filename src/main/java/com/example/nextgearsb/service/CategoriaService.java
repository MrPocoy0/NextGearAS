package com.example.nextgearsb.service;

import com.example.nextgearsb.model.Categoria;
import com.example.nextgearsb.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Optional<Categoria> findById(Long id) {
        return categoriaRepository.findById(id);
    }

    public Optional<Categoria> findByNombre(String nombre) {
        return categoriaRepository.findByNombre(nombre);
    }

    public List<Categoria> findByCategoriaPadreIsNull() {
        return categoriaRepository.findByCategoriaPadreIsNull();
    }

    public void delete(Long id) {
        categoriaRepository.deleteById(id);
    }
}
