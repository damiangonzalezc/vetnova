package com.vetnova.reportes.ReporteStock.Controller;

import com.vetnova.reportes.ReporteStock.Model.ReporteStock;
import com.vetnova.reportes.ReporteStock.Service.ReporteStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reportes-stock")
public class ReporteStockController {

    @Autowired
    private ReporteStockService reporteStockService;

    // GET /api/v1/reportes-stock
    @GetMapping
    public ResponseEntity<List<ReporteStock>> getAll() {
        return ResponseEntity.ok(reporteStockService.listar());
    }

    // GET /api/v1/reportes-stock/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ReporteStock> getById(@PathVariable Long id) {
        return reporteStockService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/v1/reportes-stock/reporte/{reporteId}
    @GetMapping("/reporte/{reporteId}")
    public ResponseEntity<ReporteStock> getByReporteId(@PathVariable Long reporteId) {
        return reporteStockService.obtenerPorReporteId(reporteId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/v1/reportes-stock
    @PostMapping
    public ResponseEntity<ReporteStock> create(@RequestBody ReporteStock reporteStock) {
        ReporteStock creado = reporteStockService.guardar(reporteStock);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // PUT /api/v1/reportes-stock/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ReporteStock> update(@PathVariable Long id, @RequestBody ReporteStock reporteStock) {
        try {
            return ResponseEntity.ok(reporteStockService.actualizar(id, reporteStock));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/v1/reportes-stock/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            reporteStockService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
