package com.vaetnova.facturacion.service;

import com.vaetnova.facturacion.model.DocumentoTributario;
import com.vaetnova.facturacion.repository.DocumentoTributarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class DocumentoTributarioService {

    @Autowired
    private DocumentoTributarioRepository documentoTributarioRepository;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    public DocumentoTributario crear(DocumentoTributario documento) {
        documento.setFechaEmision(new Date());
        documento.setEstadoSII("PENDIENTE");
        // Calcular IVA y total automáticamente si no vienen seteados
        if (documento.getIva() == null || documento.getIva() == 0) {
            documento.setIva(documento.getNeto() * 0.19);
        }
        if (documento.getTotal() == null || documento.getTotal() == 0) {
            documento.setTotal(documento.getNeto() + documento.getIva());
        }
        return documentoTributarioRepository.save(documento);
    }

    public List<DocumentoTributario> listar() {
        return documentoTributarioRepository.findAll();
    }

    public DocumentoTributario buscarPorId(Long id) {
        return documentoTributarioRepository.findById(id).orElse(null);
    }

    public DocumentoTributario modificar(Long id, DocumentoTributario documento) {
        DocumentoTributario existente = documentoTributarioRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setOrdenId(documento.getOrdenId());
            existente.setClienteId(documento.getClienteId());
            existente.setTipo(documento.getTipo());
            existente.setFolio(documento.getFolio());
            existente.setNeto(documento.getNeto());
            existente.setIva(documento.getIva());
            existente.setTotal(documento.getTotal());
            existente.setEstadoSII(documento.getEstadoSII());
            existente.setRutEmisor(documento.getRutEmisor());
            existente.setSucursal(documento.getSucursal());
            return documentoTributarioRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        documentoTributarioRepository.deleteById(id);
    }

    // ─── CONSULTAS ESPECÍFICAS ───────────────────────────────────────────────────

    public List<DocumentoTributario> buscarPorCliente(Long clienteId) {
        return documentoTributarioRepository.findByClienteId(clienteId);
    }

    public List<DocumentoTributario> buscarPorOrden(Long ordenId) {
        return documentoTributarioRepository.findByOrdenId(ordenId);
    }

    public List<DocumentoTributario> buscarPorSucursal(String sucursal) {
        return documentoTributarioRepository.findBySucursal(sucursal);
    }

    public List<DocumentoTributario> buscarPorEstadoSII(String estado) {
        return documentoTributarioRepository.findByEstadoSII(estado);
    }

    // ─── LÓGICA DE DOMINIO (del UML) ────────────────────────────────────────────

    /** Emite el documento: cambia estado a EMITIDO */
    public DocumentoTributario emitir(Long id) {
        DocumentoTributario doc = documentoTributarioRepository.findById(id).orElse(null);
        if (doc != null) {
            doc.setEstadoSII("EMITIDO");
            return documentoTributarioRepository.save(doc);
        }
        return null;
    }

    /** Anula el documento: cambia estado a ANULADO */
    public DocumentoTributario anular(Long id, String motivo) {
        DocumentoTributario doc = documentoTributarioRepository.findById(id).orElse(null);
        if (doc != null) {
            doc.setEstadoSII("ANULADO");
            return documentoTributarioRepository.save(doc);
        }
        return null;
    }

    /** Marca el documento como enviado al SII */
    public DocumentoTributario marcarEnviadoSII(Long id) {
        DocumentoTributario doc = documentoTributarioRepository.findById(id).orElse(null);
        if (doc != null) {
            doc.setEstadoSII("ENVIADO_SII");
            return documentoTributarioRepository.save(doc);
        }
        return null;
    }
}
