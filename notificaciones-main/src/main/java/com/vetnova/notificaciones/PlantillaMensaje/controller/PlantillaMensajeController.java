package com.vetnova.notificaciones.PlantillaMensaje.controller;

import com.vetnova.notificaciones.PlantillaMensaje.model.PlantillaMensaje;
import com.vetnova.notificaciones.PlantillaMensaje.service.PlantillaMensajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/plantillas")
public class PlantillaMensajeController {

    @Autowired
    private PlantillaMensajeService plantillaMensajeService;

    @PostMapping
    public PlantillaMensaje crear(@RequestBody PlantillaMensaje plantilla) {
        return plantillaMensajeService.crear(plantilla);
    }

    @GetMapping
    public List<PlantillaMensaje> listar() {
        return plantillaMensajeService.listar();
    }

    @GetMapping("/{id}")
    public PlantillaMensaje buscarPorId(@PathVariable Long id) {
        return plantillaMensajeService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public PlantillaMensaje modificar(@PathVariable Long id, @RequestBody PlantillaMensaje plantilla) {
        return plantillaMensajeService.modificar(id, plantilla);
    }

    @PostMapping("/{id}/renderizar")
    public String renderizar(@PathVariable Long id, @RequestBody Map<String, String> variables) {
        return plantillaMensajeService.renderizar(id, variables);
    }

    @PostMapping("/{id}/validar-variables")
    public Boolean validarVariables(@PathVariable Long id, @RequestBody Map<String, String> variables) {
        return plantillaMensajeService.validarVariables(id, variables);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        plantillaMensajeService.eliminar(id);
    }
}
