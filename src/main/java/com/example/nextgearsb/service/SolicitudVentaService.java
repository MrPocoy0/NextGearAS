package com.example.nextgearsb.service;

import com.example.nextgearsb.model.SolicitudVenta;
import com.example.nextgearsb.model.Usuario;
import com.example.nextgearsb.repository.SolicitudVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SolicitudVentaService {

    @Autowired
    private SolicitudVentaRepository solicitudVentaRepository;

    public SolicitudVenta save(SolicitudVenta solicitudVenta) {
        return solicitudVentaRepository.save(solicitudVenta);
    }

    public Optional<SolicitudVenta> findById(Long id) {
        return solicitudVentaRepository.findById(id);
    }

    public List<SolicitudVenta> findByUsuario(Usuario usuario) {
        return solicitudVentaRepository.findByUsuario(usuario);
    }

    public List<SolicitudVenta> findByEstado(SolicitudVenta.EstadoSolicitud estado) {
        return solicitudVentaRepository.findByEstado(estado);
    }

    public void delete(Long id) {
        solicitudVentaRepository.deleteById(id);
    }
}
