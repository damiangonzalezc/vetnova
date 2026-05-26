package com.vetnova.notificaciones.CanalNotificacion.service;

import com.vetnova.notificaciones.CanalNotificacion.model.CanalNotificacion;
import com.vetnova.notificaciones.CanalNotificacion.repository.CanalNotificacionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CanalNotificacionService {

    @Autowired
    private CanalNotificacionRepository canalNotificacionRepository;

    public CanalNotificacion crear(CanalNotificacion canal) {
        return canalNotificacionRepository.save(canal);
    }

    public List<CanalNotificacion> listar() {
        return canalNotificacionRepository.findAll();
    }

    public CanalNotificacion buscarPorId(Long id) {
        return canalNotificacionRepository.findById(id).orElse(null);
    }

    public CanalNotificacion modificar(Long id, CanalNotificacion datos) {
        CanalNotificacion existente = canalNotificacionRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setNombre(datos.getNombre());
            existente.setTipo(datos.getTipo());
            existente.setActivo(datos.getActivo());
            existente.setConfiguracion(datos.getConfiguracion());
            existente.setSucursal(datos.getSucursal());
            return canalNotificacionRepository.save(existente);
        }
        return null;
    }

    public CanalNotificacion activar(Long id) {
        CanalNotificacion canal = canalNotificacionRepository.findById(id).orElse(null);
        if (canal != null) {
            canal.setActivo(true);
            return canalNotificacionRepository.save(canal);
        }
        return null;
    }

    public CanalNotificacion desactivar(Long id) {
        CanalNotificacion canal = canalNotificacionRepository.findById(id).orElse(null);
        if (canal != null) {
            canal.setActivo(false);
            return canalNotificacionRepository.save(canal);
        }
        return null;
    }

    public void eliminar(Long id) {
        canalNotificacionRepository.deleteById(id);
    }
}
