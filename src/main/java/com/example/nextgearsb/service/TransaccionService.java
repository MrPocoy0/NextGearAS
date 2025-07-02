package com.example.nextgearsb.service;

import com.example.nextgearsb.model.Transaccion;
import com.example.nextgearsb.repository.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransaccionService {

    @Autowired
    private TransaccionRepository transaccionRepository;

    public Transaccion save(Transaccion transaccion) {
        return transaccionRepository.save(transaccion);
    }

    public Optional<Transaccion> findById(Long id) {
        return transaccionRepository.findById(id);
    }

    public List<Transaccion> findByEstado(Transaccion.EstadoTransaccion estado) {
        return transaccionRepository.findByEstado(estado);
    }

    public List<Transaccion> findByFechaTransaccionBetween(LocalDateTime inicio, LocalDateTime fin) {
        return transaccionRepository.findByFechaTransaccionBetween(inicio, fin);
    }

    public void delete(Long id) {
        transaccionRepository.deleteById(id);
    }
}