package com.vetnova.notificaciones.HistorialMensaje.service;

import com.vetnova.notificaciones.HistorialMensaje.model.HistorialMensaje;
import com.vetnova.notificaciones.HistorialMensaje.repository.HistorialMensajeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class HistorialMensajeService {

    @Autowired
    private HistorialMensajeRepository historialMensajeRepository;

    public HistorialMensaje registrar(HistorialMensaje historial) {
        historial.setFecha(new Date());
        return historialMensajeRepository.save(historial);
    }

    public List<HistorialMensaje> listar() {
        return historialMensajeRepository.findAll();
    }

    public HistorialMensaje buscarPorId(Long id) {
        return historialMensajeRepository.findById(id).orElse(null);
    }

    public List<HistorialMensaje> getHistorialPorDestinatario(Long destinatarioId) {
        return historialMensajeRepository.findByDestinatarioId(destinatarioId);
    }

    public List<HistorialMensaje> getHistorialPorNotificacion(Long notificacionId) {
        return historialMensajeRepository.findByNotificacionId(notificacionId);
    }

    public HistorialMensaje modificar(Long id, HistorialMensaje datos) {
        HistorialMensaje existente = historialMensajeRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setEstado(datos.getEstado());
            existente.setDetalle(datos.getDetalle());
            return historialMensajeRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        historialMensajeRepository.deleteById(id);
    }
}
