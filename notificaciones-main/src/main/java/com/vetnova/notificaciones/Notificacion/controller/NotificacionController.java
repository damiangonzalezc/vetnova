package com.vetnova.notificaciones.Notificacion.controller;

import com.vetnova.notificaciones.Notificacion.model.Notificacion;
import com.vetnova.notificaciones.Notificacion.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/notificaciones")
public class NotificacionController {

    @Autowired
    private NotificacionService notificacionService;

    @PostMapping
    public Notificacion crear(@RequestBody Notificacion notificacion) {
        return notificacionService.crear(notificacion);
    }

    @GetMapping
    public List<Notificacion> listar() {
        return notificacionService.listar();
    }

    @GetMapping("/{id}")
    public Notificacion buscarPorId(@PathVariable Long id) {
        return notificacionService.buscarPorId(id);
    }

    @GetMapping("/destinatario/{destinatarioId}")
    public List<Notificacion> buscarPorDestinatario(@PathVariable Long destinatarioId) {
        return notificacionService.buscarPorDestinatario(destinatarioId);
    }

    @PutMapping("/{id}")
    public Notificacion modificar(@PathVariable Long id, @RequestBody Notificacion notificacion) {
        return notificacionService.modificar(id, notificacion);
    }

    @PutMapping("/{id}/enviar")
    public Notificacion enviar(@PathVariable Long id) {
        return notificacionService.enviar(id);
    }

    @PutMapping("/{id}/reintentar")
    public Notificacion reintentar(@PathVariable Long id) {
        return notificacionService.reintentar(id);
    }

    @PutMapping("/{id}/marcar-leida")
    public Notificacion marcarLeida(@PathVariable Long id) {
        return notificacionService.marcarLeida(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        notificacionService.eliminar(id);
    }
}
