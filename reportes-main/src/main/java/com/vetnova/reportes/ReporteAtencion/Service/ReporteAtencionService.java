package com.vetnova.reportes.ReporteAtencion.Service;

import com.vetnova.reportes.ReporteAtencion.Model.ReporteAtencion;
import com.vetnova.reportes.ReporteAtencion.Repository.ReporteAtencionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReporteAtencionService {

    @Autowired
    private ReporteAtencionRepository reporteAtencionRepository;

    // GET todos
    public List<ReporteAtencion> listar() {
        return reporteAtencionRepository.findAll();
    }

    // GET por ID
    public Optional<ReporteAtencion> obtenerPorId(Long id) {
        return reporteAtencionRepository.findById(id);
    }

    // GET por reporteId
    public Optional<ReporteAtencion> obtenerPorReporteId(Long reporteId) {
        return reporteAtencionRepository.findByReporteId(reporteId);
    }

    // POST - crear
    public ReporteAtencion guardar(ReporteAtencion reporteAtencion) {
        calcularIndicadores(reporteAtencion);
        return reporteAtencionRepository.save(reporteAtencion);
    }

    // PUT - actualizar
    public ReporteAtencion actualizar(Long id, ReporteAtencion datos) {
        ReporteAtencion existente = reporteAtencionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ReporteAtencion no encontrado con id: " + id));

        existente.setReporteId(datos.getReporteId());
        existente.setTotalCitas(datos.getTotalCitas());
        existente.setCitasRealizadas(datos.getCitasRealizadas());
        existente.setCitasCanceladas(datos.getCitasCanceladas());
        existente.setCitasAusentes(datos.getCitasAusentes());
        existente.setAtencionPorVeterinario(datos.getAtencionPorVeterinario());
        existente.setAtencionPorServicio(datos.getAtencionPorServicio());

        calcularIndicadores(existente);
        return reporteAtencionRepository.save(existente);
    }

    // DELETE
    public void eliminar(Long id) {
        if (!reporteAtencionRepository.existsById(id)) {
            throw new RuntimeException("ReporteAtencion no encontrado con id: " + id);
        }
        reporteAtencionRepository.deleteById(id);
    }

    // Calcula totalCitas automaticamente si los datos parciales están disponibles
    private void calcularIndicadores(ReporteAtencion r) {
        if (r.getCitasRealizadas() != null && r.getCitasCanceladas() != null && r.getCitasAusentes() != null) {
            r.setTotalCitas(r.getCitasRealizadas() + r.getCitasCanceladas() + r.getCitasAusentes());
        }
    }
}
