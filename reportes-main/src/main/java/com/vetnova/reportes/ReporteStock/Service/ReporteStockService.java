package com.vetnova.reportes.ReporteStock.Service;

import com.vetnova.reportes.ReporteStock.Model.ReporteStock;
import com.vetnova.reportes.ReporteStock.Repository.ReporteStockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReporteStockService {

    @Autowired
    private ReporteStockRepository reporteStockRepository;

    // GET todos
    public List<ReporteStock> listar() {
        return reporteStockRepository.findAll();
    }

    // GET por ID
    public Optional<ReporteStock> obtenerPorId(Long id) {
        return reporteStockRepository.findById(id);
    }

    // GET por reporteId
    public Optional<ReporteStock> obtenerPorReporteId(Long reporteId) {
        return reporteStockRepository.findByReporteId(reporteId);
    }

    // POST - crear
    public ReporteStock guardar(ReporteStock reporteStock) {
        calcularIndicadores(reporteStock);
        return reporteStockRepository.save(reporteStock);
    }

    // PUT - actualizar
    public ReporteStock actualizar(Long id, ReporteStock datos) {
        ReporteStock existente = reporteStockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ReporteStock no encontrado con id: " + id));

        existente.setReporteId(datos.getReporteId());
        existente.setProductosConStockCritico(datos.getProductosConStockCritico());
        existente.setProductosEnTransito(datos.getProductosEnTransito());
        existente.setStockPorSucursal(datos.getStockPorSucursal());
        existente.setMovimientosRecientes(datos.getMovimientosRecientes());

        calcularIndicadores(existente);
        return reporteStockRepository.save(existente);
    }

    // DELETE
    public void eliminar(Long id) {
        if (!reporteStockRepository.existsById(id)) {
            throw new RuntimeException("ReporteStock no encontrado con id: " + id);
        }
        reporteStockRepository.deleteById(id);
    }

    // Calcula el total de productos en transito desde stockPorSucursal si está disponible
    private void calcularIndicadores(ReporteStock r) {
        if (r.getStockPorSucursal() != null && !r.getStockPorSucursal().isEmpty()) {
            // Productos en tránsito = suma de todos los movimientos recientes negativos (salidas)
            if (r.getMovimientosRecientes() != null) {
                int enTransito = (int) r.getMovimientosRecientes().values().stream()
                        .filter(v -> v < 0)
                        .count();
                r.setProductosEnTransito(enTransito);
            }
        }
    }
}
