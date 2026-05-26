package com.vetnova.notificaciones.ConfiguracionAlerta.service;

import com.vetnova.notificaciones.ConfiguracionAlerta.model.ConfiguracionAlerta;
import com.vetnova.notificaciones.ConfiguracionAlerta.repository.ConfiguracionAlertaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ConfiguracionAlertaService {

    @Autowired
    private ConfiguracionAlertaRepository configuracionAlertaRepository;

    public ConfiguracionAlerta crear(ConfiguracionAlerta configuracionAlerta) {
        return configuracionAlertaRepository.save(configuracionAlerta);
    }

    public List<ConfiguracionAlerta> listar() {
        return configuracionAlertaRepository.findAll();
    }

    public ConfiguracionAlerta buscarPorId(Long id) {
        return configuracionAlertaRepository.findById(id).orElse(null);
    }

    public ConfiguracionAlerta modificar(Long id, ConfiguracionAlerta datos) {
        ConfiguracionAlerta existente = configuracionAlertaRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setTipo(datos.getTipo());
            existente.setActiva(datos.getActiva());
            existente.setAnticipacionHoras(datos.getAnticipacionHoras());
            existente.setCanalesActivos(datos.getCanalesActivos());
            existente.setSucursal(datos.getSucursal());
            return configuracionAlertaRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        configuracionAlertaRepository.deleteById(id);
    }

    public Boolean estaActiva(String tipo) {
        List<ConfiguracionAlerta> configs = configuracionAlertaRepository.findByTipo(tipo);
        return configs.stream().anyMatch(ConfiguracionAlerta::getActiva);
    }
}
