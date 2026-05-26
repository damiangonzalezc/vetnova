package com.vaetnova.facturacion.controller;

import com.vaetnova.facturacion.model.AnulacionDocumento;
import com.vaetnova.facturacion.service.AnulacionDocumentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/anulaciones")
public class AnulacionDocumentoController {

    @Autowired
    private AnulacionDocumentoService anulacionDocumentoService;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    @PostMapping
    public AnulacionDocumento crear(@RequestBody AnulacionDocumento anulacion) {
        return anulacionDocumentoService.crear(anulacion);
    }

    @GetMapping
    public List<AnulacionDocumento> listar() {
        return anulacionDocumentoService.listar();
    }

    @GetMapping("/{id}")
    public AnulacionDocumento buscarPorId(@PathVariable Long id) {
        return anulacionDocumentoService.buscarPorId(id);
    }

    @GetMapping("/documento/{documentoId}")
    public AnulacionDocumento buscarPorDocumentoId(@PathVariable Long documentoId) {
        return anulacionDocumentoService.buscarPorDocumentoId(documentoId);
    }

    @PutMapping("/{id}")
    public AnulacionDocumento modificar(@PathVariable Long id,
                                        @RequestBody AnulacionDocumento anulacion) {
        return anulacionDocumentoService.modificar(id, anulacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        anulacionDocumentoService.eliminar(id);
    }

    // ─── ACCIONES DE DOMINIO ─────────────────────────────────────────────────────

    @PutMapping("/{id}/registrar")
    public AnulacionDocumento registrar(@PathVariable Long id) {
        return anulacionDocumentoService.registrar(id);
    }

    @PutMapping("/{id}/notificar-sii")
    public AnulacionDocumento notificarSII(@PathVariable Long id) {
        return anulacionDocumentoService.notificarSII(id);
    }
}
