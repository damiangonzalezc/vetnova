package com.vetnova.notificaciones.CanalNotificacion.controller;

import com.vetnova.notificaciones.CanalNotificacion.model.CanalNotificacion;
import com.vetnova.notificaciones.CanalNotificacion.service.CanalNotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/canales")
public class CanalNotificacionController {

    @Autowired
    private CanalNotificacionService canalNotificacionService;

    @PostMapping
    public CanalNotificacion crear(@RequestBody CanalNotificacion canal) {
        return canalNotificacionService.crear(canal);
    }

    @GetMapping
    public List<CanalNotificacion> listar() {
        return canalNotificacionService.listar();
    }

    @GetMapping("/{id}")
    public CanalNotificacion buscarPorId(@PathVariable Long id) {
        return canalNotificacionService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public CanalNotificacion modificar(@PathVariable Long id, @RequestBody CanalNotificacion canal) {
        return canalNotificacionService.modificar(id, canal);
    }

    @PutMapping("/{id}/activar")
    public CanalNotificacion activar(@PathVariable Long id) {
        return canalNotificacionService.activar(id);
    }

    @PutMapping("/{id}/desactivar")
    public CanalNotificacion desactivar(@PathVariable Long id) {
        return canalNotificacionService.desactivar(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        canalNotificacionService.eliminar(id);
    }
}
