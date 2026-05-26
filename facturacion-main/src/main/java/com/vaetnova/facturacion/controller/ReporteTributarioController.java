package com.vaetnova.facturacion.controller;

import com.vaetnova.facturacion.model.ReporteTributario;
import com.vaetnova.facturacion.service.ReporteTributarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reportes")
public class ReporteTributarioController {

    @Autowired
    private ReporteTributarioService reporteTributarioService;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    @PostMapping
    public ReporteTributario crear(@RequestBody ReporteTributario reporte) {
        return reporteTributarioService.crear(reporte);
    }

    @GetMapping
    public List<ReporteTributario> listar() {
        return reporteTributarioService.listar();
    }

    @GetMapping("/{id}")
    public ReporteTributario buscarPorId(@PathVariable Long id) {
        return reporteTributarioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ReporteTributario modificar(@PathVariable Long id,
                                       @RequestBody ReporteTributario reporte) {
        return reporteTributarioService.modificar(id, reporte);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        reporteTributarioService.eliminar(id);
    }

    // ─── CONSULTAS ───────────────────────────────────────────────────────────────

    @GetMapping("/sucursal/{sucursal}")
    public List<ReporteTributario> porSucursal(@PathVariable String sucursal) {
        return reporteTributarioService.buscarPorSucursal(sucursal);
    }

    @GetMapping("/sucursal/{sucursal}/periodo/{periodo}")
    public ReporteTributario porSucursalYPeriodo(@PathVariable String sucursal,
                                                  @PathVariable String periodo) {
        return reporteTributarioService.buscarPorSucursalYPeriodo(sucursal, periodo);
    }

    // ─── ACCIÓN DE DOMINIO: generar reporte automáticamente ──────────────────────

    @PostMapping("/generar")
    public ReporteTributario generar(@RequestParam String sucursal,
                                     @RequestParam String periodo) {
        return reporteTributarioService.generar(sucursal, periodo);
    }
}
