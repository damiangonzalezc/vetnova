package com.vetnova.notificaciones.Notificacion.service;

import com.vetnova.notificaciones.Notificacion.model.Notificacion;
import com.vetnova.notificaciones.Notificacion.repository.NotificacionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    public Notificacion crear(Notificacion notificacion) {
        notificacion.setEstado("PENDIENTE");
        notificacion.setIntentos(0);
        return notificacionRepository.save(notificacion);
    }

    public List<Notificacion> listar() {
        return notificacionRepository.findAll();
    }

    public Notificacion buscarPorId(Long id) {
        return notificacionRepository.findById(id).orElse(null);
    }

    public List<Notificacion> buscarPorDestinatario(Long destinatarioId) {
        return notificacionRepository.findByDestinatarioId(destinatarioId);
    }

    public Notificacion modificar(Long id, Notificacion datos) {
        Notificacion existente = notificacionRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setDestinatarioId(datos.getDestinatarioId());
            existente.setTipoDestinatario(datos.getTipoDestinatario());
            existente.setCanal(datos.getCanal());
            existente.setMotivo(datos.getMotivo());
            existente.setAsunto(datos.getAsunto());
            existente.setMensaje(datos.getMensaje());
            existente.setEstado(datos.getEstado());
            existente.setProgramadaPara(datos.getProgramadaPara());
            return notificacionRepository.save(existente);
        }
        return null;
    }

    public Notificacion enviar(Long id) {
        Notificacion notificacion = notificacionRepository.findById(id).orElse(null);
        if (notificacion != null) {
            notificacion.setEstado("ENVIADA");
            notificacion.setEnviadaEn(new Date());
            return notificacionRepository.save(notificacion);
        }
        return null;
    }

    public Notificacion reintentar(Long id) {
        Notificacion notificacion = notificacionRepository.findById(id).orElse(null);
        if (notificacion != null) {
            notificacion.setIntentos(notificacion.getIntentos() + 1);
            notificacion.setEstado("REINTENTANDO");
            return notificacionRepository.save(notificacion);
        }
        return null;
    }

    public Notificacion marcarLeida(Long id) {
        Notificacion notificacion = notificacionRepository.findById(id).orElse(null);
        if (notificacion != null) {
            notificacion.setEstado("LEIDA");
            return notificacionRepository.save(notificacion);
        }
        return null;
    }

    public void eliminar(Long id) {
        notificacionRepository.deleteById(id);
    }
}
