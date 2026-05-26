package com.vetnova.reportes.ReporteVenta.Service;

import com.vetnova.reportes.ReporteVenta.Model.ReporteVenta;
import com.vetnova.reportes.ReporteVenta.Repository.ReporteVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReporteVentaService {

    @Autowired
    private ReporteVentaRepository reporteVentaRepository;

    // GET todos
    public List<ReporteVenta> listar() {
        return reporteVentaRepository.findAll();
    }

    // GET por ID
    public Optional<ReporteVenta> obtenerPorId(Long id) {
        return reporteVentaRepository.findById(id);
    }

    // GET por reporteId
    public Optional<ReporteVenta> obtenerPorReporteId(Long reporteId) {
        return reporteVentaRepository.findByReporteId(reporteId);
    }

    // POST - crear
    public ReporteVenta guardar(ReporteVenta reporteVenta) {
        calcularIndicadores(reporteVenta);
        return reporteVentaRepository.save(reporteVenta);
    }

    // PUT - actualizar
    public ReporteVenta actualizar(Long id, ReporteVenta datos) {
        ReporteVenta existente = reporteVentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ReporteVenta no encontrado con id: " + id));

        existente.setReporteId(datos.getReporteId());
        existente.setTotalOrdenes(datos.getTotalOrdenes());
        existente.setMontoTotal(datos.getMontoTotal());
        existente.setProductosVendidos(datos.getProductosVendidos());
        existente.setVentaPorProducto(datos.getVentaPorProducto());
        existente.setVentaPorPeriodo(datos.getVentaPorPeriodo());

        calcularIndicadores(existente);
        return reporteVentaRepository.save(existente);
    }

    // DELETE
    public void eliminar(Long id) {
        if (!reporteVentaRepository.existsById(id)) {
            throw new RuntimeException("ReporteVenta no encontrado con id: " + id);
        }
        reporteVentaRepository.deleteById(id);
    }

    // Calcula monto total desde ventaPorPeriodo si está disponible
    private void calcularIndicadores(ReporteVenta r) {
        if (r.getVentaPorPeriodo() != null && !r.getVentaPorPeriodo().isEmpty()) {
            double total = r.getVentaPorPeriodo().values().stream()
                    .mapToDouble(Double::doubleValue)
                    .sum();
            r.setMontoTotal(total);
        }
        if (r.getVentaPorProducto() != null && !r.getVentaPorProducto().isEmpty()) {
            int totalProductos = r.getVentaPorProducto().values().stream()
                    .mapToInt(Integer::intValue)
                    .sum();
            r.setProductosVendidos(totalProductos);
        }
    }
}
