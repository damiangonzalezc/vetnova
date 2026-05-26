package com.vaetnova.facturacion.controller;

import com.vaetnova.facturacion.model.Folio;
import com.vaetnova.facturacion.service.FolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/folios")
public class FolioController {

    @Autowired
    private FolioService folioService;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    @PostMapping
    public Folio crear(@RequestBody Folio folio) {
        return folioService.crear(folio);
    }

    @GetMapping
    public List<Folio> listar() {
        return folioService.listar();
    }

    @GetMapping("/{id}")
    public Folio buscarPorId(@PathVariable Long id) {
        return folioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Folio modificar(@PathVariable Long id, @RequestBody Folio folio) {
        return folioService.modificar(id, folio);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        folioService.eliminar(id);
    }

    // ─── CONSULTAS ───────────────────────────────────────────────────────────────

    @GetMapping("/sucursal/{sucursal}")
    public List<Folio> porSucursal(@PathVariable String sucursal) {
        return folioService.buscarPorSucursal(sucursal);
    }

    @GetMapping("/activos")
    public List<Folio> activos() {
        return folioService.listarActivos();
    }

    // ─── ACCIONES DE DOMINIO ─────────────────────────────────────────────────────

    @PutMapping("/{id}/cargar")
    public Folio cargar(@PathVariable Long id, @RequestBody Map<String, Integer> rango) {
        Integer desde = rango.get("folioDesde");
        Integer hasta = rango.get("folioHasta");
        return folioService.cargar(id, desde, hasta);
    }

    @GetMapping("/{id}/siguiente")
    public Integer getSiguienteFolio(@PathVariable Long id) {
        return folioService.getSiguienteFolio(id);
    }

    @GetMapping("/{id}/stock-bajo")
    public Boolean stockBajo(@PathVariable Long id) {
        return folioService.stockBajo(id);
    }
}
