package com.vetnova.reportes.ReporteAtencion.Controller;

import com.vetnova.reportes.ReporteAtencion.Model.ReporteAtencion;
import com.vetnova.reportes.ReporteAtencion.Service.ReporteAtencionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reportes-atencion")
public class ReporteAtencionController {

    @Autowired
    private ReporteAtencionService reporteAtencionService;

    // GET /api/v1/reportes-atencion
    @GetMapping
    public ResponseEntity<List<ReporteAtencion>> getAll() {
        return ResponseEntity.ok(reporteAtencionService.listar());
    }

    // GET /api/v1/reportes-atencion/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ReporteAtencion> getById(@PathVariable Long id) {
        return reporteAtencionService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/v1/reportes-atencion/reporte/{reporteId}
    @GetMapping("/reporte/{reporteId}")
    public ResponseEntity<ReporteAtencion> getByReporteId(@PathVariable Long reporteId) {
        return reporteAtencionService.obtenerPorReporteId(reporteId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/v1/reportes-atencion
    @PostMapping
    public ResponseEntity<ReporteAtencion> create(@RequestBody ReporteAtencion reporteAtencion) {
        ReporteAtencion creado = reporteAtencionService.guardar(reporteAtencion);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // PUT /api/v1/reportes-atencion/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ReporteAtencion> update(@PathVariable Long id, @RequestBody ReporteAtencion reporteAtencion) {
        try {
            return ResponseEntity.ok(reporteAtencionService.actualizar(id, reporteAtencion));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/v1/reportes-atencion/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            reporteAtencionService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
