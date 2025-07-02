package com.example.nextgearsb.service;

import com.example.nextgearsb.model.EstadisticaVenta;
import com.example.nextgearsb.repository.EstadisticaVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EstadisticaVentaService {

    @Autowired
    private EstadisticaVentaRepository estadisticaVentaRepository;

    public EstadisticaVenta save(EstadisticaVenta estadisticaVenta) {
        return estadisticaVentaRepository.save(estadisticaVenta);
    }

    public Optional<EstadisticaVenta> findById(Long id) {
        return estadisticaVentaRepository.findById(id);
    }

    public Optional<EstadisticaVenta> findByFecha(LocalDate fecha) {
        return estadisticaVentaRepository.findByFecha(fecha);
    }

    public List<EstadisticaVenta> findByFechaBetween(LocalDate inicio, LocalDate fin) {
        return estadisticaVentaRepository.findByFechaBetween(inicio, fin);
    }

    public void delete(Long id) {
        estadisticaVentaRepository.deleteById(id);
    }
}