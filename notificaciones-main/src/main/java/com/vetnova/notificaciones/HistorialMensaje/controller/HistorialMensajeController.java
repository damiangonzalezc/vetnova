package com.vetnova.notificaciones.HistorialMensaje.controller;

import com.vetnova.notificaciones.HistorialMensaje.model.HistorialMensaje;
import com.vetnova.notificaciones.HistorialMensaje.service.HistorialMensajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/historial")
public class HistorialMensajeController {

    @Autowired
    private HistorialMensajeService historialMensajeService;

    @PostMapping
    public HistorialMensaje registrar(@RequestBody HistorialMensaje historial) {
        return historialMensajeService.registrar(historial);
    }

    @GetMapping
    public List<HistorialMensaje> listar() {
        return historialMensajeService.listar();
    }

    @GetMapping("/{id}")
    public HistorialMensaje buscarPorId(@PathVariable Long id) {
        return historialMensajeService.buscarPorId(id);
    }

    @GetMapping("/destinatario/{destinatarioId}")
    public List<HistorialMensaje> getHistorialPorDestinatario(@PathVariable Long destinatarioId) {
        return historialMensajeService.getHistorialPorDestinatario(destinatarioId);
    }

    @GetMapping("/notificacion/{notificacionId}")
    public List<HistorialMensaje> getHistorialPorNotificacion(@PathVariable Long notificacionId) {
        return historialMensajeService.getHistorialPorNotificacion(notificacionId);
    }

    @PutMapping("/{id}")
    public HistorialMensaje modificar(@PathVariable Long id, @RequestBody HistorialMensaje historial) {
        return historialMensajeService.modificar(id, historial);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        historialMensajeService.eliminar(id);
    }
}
