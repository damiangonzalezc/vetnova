package com.vetnova.notificaciones.PlantillaMensaje.service;

import com.vetnova.notificaciones.PlantillaMensaje.model.PlantillaMensaje;
import com.vetnova.notificaciones.PlantillaMensaje.repository.PlantillaMensajeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class PlantillaMensajeService {

    @Autowired
    private PlantillaMensajeRepository plantillaMensajeRepository;

    public PlantillaMensaje crear(PlantillaMensaje plantilla) {
        return plantillaMensajeRepository.save(plantilla);
    }

    public List<PlantillaMensaje> listar() {
        return plantillaMensajeRepository.findAll();
    }

    public PlantillaMensaje buscarPorId(Long id) {
        return plantillaMensajeRepository.findById(id).orElse(null);
    }

    public PlantillaMensaje modificar(Long id, PlantillaMensaje datos) {
        PlantillaMensaje existente = plantillaMensajeRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setMotivo(datos.getMotivo());
            existente.setCanal(datos.getCanal());
            existente.setAsunto(datos.getAsunto());
            existente.setCuerpo(datos.getCuerpo());
            existente.setVariablesRequeridas(datos.getVariablesRequeridas());
            existente.setActiva(datos.getActiva());
            return plantillaMensajeRepository.save(existente);
        }
        return null;
    }

    // Renderiza la plantilla reemplazando las variables {{variable}} por sus valores
    public String renderizar(Long id, Map<String, String> variables) {
        PlantillaMensaje plantilla = plantillaMensajeRepository.findById(id).orElse(null);
        if (plantilla == null) return null;
        String resultado = plantilla.getCuerpo();
        for (Map.Entry<String, String> entry : variables.entrySet()) {
            resultado = resultado.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        return resultado;
    }

    // Valida que todas las variables requeridas estén presentes
    public Boolean validarVariables(Long id, Map<String, String> variables) {
        PlantillaMensaje plantilla = plantillaMensajeRepository.findById(id).orElse(null);
        if (plantilla == null) return false;
        if (plantilla.getVariablesRequeridas() == null) return true;
        return variables.keySet().containsAll(plantilla.getVariablesRequeridas());
    }

    public void eliminar(Long id) {
        plantillaMensajeRepository.deleteById(id);
    }
}
