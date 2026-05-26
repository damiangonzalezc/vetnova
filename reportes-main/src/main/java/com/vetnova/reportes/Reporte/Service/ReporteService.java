package com.vetnova.reportes.Reporte.Service;

import com.vetnova.reportes.Reporte.Model.Reporte;
import com.vetnova.reportes.Reporte.Repository.ReporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ReporteService {

    @Autowired
    private ReporteRepository reporteRepository;

    // GET todos
    public List<Reporte> listar() {
        return reporteRepository.findAll();
    }

    // GET por ID
    public Optional<Reporte> obtenerPorId(Long id) {
        return reporteRepository.findById(id);
    }

    // GET por sucursal
    public List<Reporte> filtrarPorSucursal(String sucursal) {
        return reporteRepository.findBySucursal(sucursal);
    }

    // GET por tipo
    public List<Reporte> filtrarPorTipo(String tipo) {
        return reporteRepository.findByTipo(tipo);
    }

    // POST - crear
    public Reporte guardar(Reporte reporte) {
        reporte.setGeneradoEn(LocalDate.now());
        if (reporte.getEstado() == null || reporte.getEstado().isBlank()) {
            reporte.setEstado("PENDIENTE");
        }
        return reporteRepository.save(reporte);
    }

    // PUT - actualizar
    public Reporte actualizar(Long id, Reporte datos) {
        Reporte existente = reporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reporte no encontrado con id: " + id));

        existente.setTipo(datos.getTipo());
        existente.setSucursal(datos.getSucursal());
        existente.setDesde(datos.getDesde());
        existente.setHasta(datos.getHasta());
        existente.setGeneradoPor(datos.getGeneradoPor());
        existente.setEstado(datos.getEstado());

        return reporteRepository.save(existente);
    }

    // DELETE
    public void eliminar(Long id) {
        if (!reporteRepository.existsById(id)) {
            throw new RuntimeException("Reporte no encontrado con id: " + id);
        }
        reporteRepository.deleteById(id);
    }
}
