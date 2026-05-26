package com.vetnova.reportes.ReporteVenta.Controller;

import com.vetnova.reportes.ReporteVenta.Model.ReporteVenta;
import com.vetnova.reportes.ReporteVenta.Service.ReporteVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reportes-venta")
public class ReporteVentaController {

    @Autowired
    private ReporteVentaService reporteVentaService;

    // GET /api/v1/reportes-venta
    @GetMapping
    public ResponseEntity<List<ReporteVenta>> getAll() {
        return ResponseEntity.ok(reporteVentaService.listar());
    }

    // GET /api/v1/reportes-venta/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ReporteVenta> getById(@PathVariable Long id) {
        return reporteVentaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/v1/reportes-venta/reporte/{reporteId}
    @GetMapping("/reporte/{reporteId}")
    public ResponseEntity<ReporteVenta> getByReporteId(@PathVariable Long reporteId) {
        return reporteVentaService.obtenerPorReporteId(reporteId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/v1/reportes-venta
    @PostMapping
    public ResponseEntity<ReporteVenta> create(@RequestBody ReporteVenta reporteVenta) {
        ReporteVenta creado = reporteVentaService.guardar(reporteVenta);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // PUT /api/v1/reportes-venta/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ReporteVenta> update(@PathVariable Long id, @RequestBody ReporteVenta reporteVenta) {
        try {
            return ResponseEntity.ok(reporteVentaService.actualizar(id, reporteVenta));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/v1/reportes-venta/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            reporteVentaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
