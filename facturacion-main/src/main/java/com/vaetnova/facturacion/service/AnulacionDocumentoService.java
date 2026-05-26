package com.vaetnova.facturacion.service;

import com.vaetnova.facturacion.model.AnulacionDocumento;
import com.vaetnova.facturacion.repository.AnulacionDocumentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class AnulacionDocumentoService {

    @Autowired
    private AnulacionDocumentoRepository anulacionDocumentoRepository;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    public AnulacionDocumento crear(AnulacionDocumento anulacion) {
        anulacion.setFechaAnulacion(new Date());
        anulacion.setEstadoSII("PENDIENTE");
        return anulacionDocumentoRepository.save(anulacion);
    }

    public List<AnulacionDocumento> listar() {
        return anulacionDocumentoRepository.findAll();
    }

    public AnulacionDocumento buscarPorId(Long id) {
        return anulacionDocumentoRepository.findById(id).orElse(null);
    }

    public AnulacionDocumento buscarPorDocumentoId(Long documentoId) {
        return anulacionDocumentoRepository.findByDocumentoId(documentoId).orElse(null);
    }

    public AnulacionDocumento modificar(Long id, AnulacionDocumento anulacion) {
        AnulacionDocumento existente = anulacionDocumentoRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setDocumentoId(anulacion.getDocumentoId());
            existente.setAdministradorId(anulacion.getAdministradorId());
            existente.setMotivo(anulacion.getMotivo());
            existente.setFechaAnulacion(anulacion.getFechaAnulacion());
            existente.setEstadoSII(anulacion.getEstadoSII());
            return anulacionDocumentoRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        anulacionDocumentoRepository.deleteById(id);
    }

    // ─── LÓGICA DE DOMINIO (del UML) ────────────────────────────────────────────

    /** Registra la anulación y marca como notificada al SII */
    public AnulacionDocumento registrar(Long id) {
        AnulacionDocumento anulacion = anulacionDocumentoRepository.findById(id).orElse(null);
        if (anulacion != null) {
            anulacion.setEstadoSII("REGISTRADO");
            return anulacionDocumentoRepository.save(anulacion);
        }
        return null;
    }

    /** Simula la notificación al SII: cambia estado a NOTIFICADO */
    public AnulacionDocumento notificarSII(Long id) {
        AnulacionDocumento anulacion = anulacionDocumentoRepository.findById(id).orElse(null);
        if (anulacion != null) {
            anulacion.setEstadoSII("NOTIFICADO");
            return anulacionDocumentoRepository.save(anulacion);
        }
        return null;
    }
}
