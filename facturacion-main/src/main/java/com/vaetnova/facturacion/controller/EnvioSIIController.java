package com.vaetnova.facturacion.controller;

import com.vaetnova.facturacion.model.EnvioSII;
import com.vaetnova.facturacion.service.EnvioSIIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/envios-sii")
public class EnvioSIIController {

    @Autowired
    private EnvioSIIService envioSIIService;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    @PostMapping
    public EnvioSII crear(@RequestBody EnvioSII envio) {
        return envioSIIService.crear(envio);
    }

    @GetMapping
    public List<EnvioSII> listar() {
        return envioSIIService.listar();
    }

    @GetMapping("/{id}")
    public EnvioSII buscarPorId(@PathVariable Long id) {
        return envioSIIService.buscarPorId(id);
    }

    @GetMapping("/documento/{documentoId}")
    public EnvioSII buscarPorDocumentoId(@PathVariable Long documentoId) {
        return envioSIIService.buscarPorDocumentoId(documentoId);
    }

    @GetMapping("/reintentados")
    public List<EnvioSII> reintentados() {
        return envioSIIService.buscarReintentados();
    }

    @PutMapping("/{id}")
    public EnvioSII modificar(@PathVariable Long id, @RequestBody EnvioSII envio) {
        return envioSIIService.modificar(id, envio);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        envioSIIService.eliminar(id);
    }

    // ─── ACCIONES DE DOMINIO ─────────────────────────────────────────────────────

    @PutMapping("/{id}/enviar")
    public EnvioSII enviar(@PathVariable Long id) {
        return envioSIIService.enviar(id);
    }

    @PutMapping("/{id}/procesar-respuesta")
    public EnvioSII procesarRespuesta(@PathVariable Long id,
                                      @RequestBody Map<String, String> body) {
        String xml = body.getOrDefault("xml", "");
        return envioSIIService.procesarRespuesta(id, xml);
    }

    @PutMapping("/{id}/reintentar")
    public EnvioSII reintentar(@PathVariable Long id) {
        return envioSIIService.reintentar(id);
    }
}
