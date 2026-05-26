package com.vetnova.reportes.Reporte.Controller;

import com.vetnova.reportes.Reporte.Model.Reporte;
import com.vetnova.reportes.Reporte.Service.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reportes")
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    // GET /api/v1/reportes
    @GetMapping
    public ResponseEntity<List<Reporte>> getAll() {
        return ResponseEntity.ok(reporteService.listar());
    }

    // GET /api/v1/reportes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Reporte> getById(@PathVariable Long id) {
        return reporteService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/v1/reportes/sucursal/{sucursal}
    @GetMapping("/sucursal/{sucursal}")
    public ResponseEntity<List<Reporte>> getBySucursal(@PathVariable String sucursal) {
        return ResponseEntity.ok(reporteService.filtrarPorSucursal(sucursal));
    }

    // GET /api/v1/reportes/tipo/{tipo}
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Reporte>> getByTipo(@PathVariable String tipo) {
        return ResponseEntity.ok(reporteService.filtrarPorTipo(tipo));
    }

    // POST /api/v1/reportes
    @PostMapping
    public ResponseEntity<Reporte> create(@RequestBody Reporte reporte) {
        Reporte creado = reporteService.guardar(reporte);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // PUT /api/v1/reportes/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Reporte> update(@PathVariable Long id, @RequestBody Reporte reporte) {
        try {
            return ResponseEntity.ok(reporteService.actualizar(id, reporte));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/v1/reportes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            reporteService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
