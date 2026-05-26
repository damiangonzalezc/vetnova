package com.vaetnova.facturacion.controller;

import com.vaetnova.facturacion.model.DocumentoTributario;
import com.vaetnova.facturacion.service.DocumentoTributarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/documentos")
public class DocumentoTributarioController {

    @Autowired
    private DocumentoTributarioService documentoTributarioService;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    @PostMapping
    public DocumentoTributario crear(@RequestBody DocumentoTributario documento) {
        return documentoTributarioService.crear(documento);
    }

    @GetMapping
    public List<DocumentoTributario> listar() {
        return documentoTributarioService.listar();
    }

    @GetMapping("/{id}")
    public DocumentoTributario buscarPorId(@PathVariable Long id) {
        return documentoTributarioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public DocumentoTributario modificar(@PathVariable Long id,
                                         @RequestBody DocumentoTributario documento) {
        return documentoTributarioService.modificar(id, documento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        documentoTributarioService.eliminar(id);
    }

    // ─── CONSULTAS ───────────────────────────────────────────────────────────────

    @GetMapping("/cliente/{clienteId}")
    public List<DocumentoTributario> porCliente(@PathVariable Long clienteId) {
        return documentoTributarioService.buscarPorCliente(clienteId);
    }

    @GetMapping("/orden/{ordenId}")
    public List<DocumentoTributario> porOrden(@PathVariable Long ordenId) {
        return documentoTributarioService.buscarPorOrden(ordenId);
    }

    @GetMapping("/sucursal/{sucursal}")
    public List<DocumentoTributario> porSucursal(@PathVariable String sucursal) {
        return documentoTributarioService.buscarPorSucursal(sucursal);
    }

    @GetMapping("/estado/{estado}")
    public List<DocumentoTributario> porEstadoSII(@PathVariable String estado) {
        return documentoTributarioService.buscarPorEstadoSII(estado);
    }

    // ─── ACCIONES DE DOMINIO ─────────────────────────────────────────────────────

    @PutMapping("/{id}/emitir")
    public DocumentoTributario emitir(@PathVariable Long id) {
        return documentoTributarioService.emitir(id);
    }

    @PutMapping("/{id}/anular")
    public DocumentoTributario anular(@PathVariable Long id,
                                      @RequestBody Map<String, String> body) {
        String motivo = body.getOrDefault("motivo", "Sin motivo especificado");
        return documentoTributarioService.anular(id, motivo);
    }

    @PutMapping("/{id}/enviar-sii")
    public DocumentoTributario enviarAlSII(@PathVariable Long id) {
        return documentoTributarioService.marcarEnviadoSII(id);
    }
}
