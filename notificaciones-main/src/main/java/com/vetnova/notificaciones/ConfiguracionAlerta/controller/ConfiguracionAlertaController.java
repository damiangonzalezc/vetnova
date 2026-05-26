package com.vetnova.notificaciones.ConfiguracionAlerta.controller;

import com.vetnova.notificaciones.ConfiguracionAlerta.model.ConfiguracionAlerta;
import com.vetnova.notificaciones.ConfiguracionAlerta.service.ConfiguracionAlertaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/configuraciones-alerta")
public class ConfiguracionAlertaController {

    @Autowired
    private ConfiguracionAlertaService configuracionAlertaService;

    @PostMapping
    public ConfiguracionAlerta crear(@RequestBody ConfiguracionAlerta configuracionAlerta) {
        return configuracionAlertaService.crear(configuracionAlerta);
    }

    @GetMapping
    public List<ConfiguracionAlerta> listar() {
        return configuracionAlertaService.listar();
    }

    @GetMapping("/{id}")
    public ConfiguracionAlerta buscarPorId(@PathVariable Long id) {
        return configuracionAlertaService.buscarPorId(id);
    }

    @GetMapping("/activa/{tipo}")
    public Boolean estaActiva(@PathVariable String tipo) {
        return configuracionAlertaService.estaActiva(tipo);
    }

    @PutMapping("/{id}")
    public ConfiguracionAlerta modificar(@PathVariable Long id, @RequestBody ConfiguracionAlerta configuracionAlerta) {
        return configuracionAlertaService.modificar(id, configuracionAlerta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        configuracionAlertaService.eliminar(id);
    }
}
