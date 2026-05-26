package com.vaetnova.facturacion.service;

import com.vaetnova.facturacion.model.EnvioSII;
import com.vaetnova.facturacion.repository.EnvioSIIRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class EnvioSIIService {

    @Autowired
    private EnvioSIIRepository envioSIIRepository;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    public EnvioSII crear(EnvioSII envio) {
        envio.setFechaEnvio(new Date());
        envio.setEstado("ENVIADO");
        envio.setReintentado(false);
        return envioSIIRepository.save(envio);
    }

    public List<EnvioSII> listar() {
        return envioSIIRepository.findAll();
    }

    public EnvioSII buscarPorId(Long id) {
        return envioSIIRepository.findById(id).orElse(null);
    }

    public EnvioSII buscarPorDocumentoId(Long documentoId) {
        return envioSIIRepository.findByDocumentoId(documentoId).orElse(null);
    }

    public EnvioSII modificar(Long id, EnvioSII envio) {
        EnvioSII existente = envioSIIRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setDocumentoId(envio.getDocumentoId());
            existente.setFechaEnvio(envio.getFechaEnvio());
            existente.setRespuestaCodigo(envio.getRespuestaCodigo());
            existente.setRespuestaDescripcion(envio.getRespuestaDescripcion());
            existente.setEstado(envio.getEstado());
            existente.setReintentado(envio.getReintentado());
            return envioSIIRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        envioSIIRepository.deleteById(id);
    }

    // ─── LÓGICA DE DOMINIO (del UML) ────────────────────────────────────────────

    /** Simula envío al SII: actualiza fecha y estado */
    public EnvioSII enviar(Long id) {
        EnvioSII envio = envioSIIRepository.findById(id).orElse(null);
        if (envio != null) {
            envio.setFechaEnvio(new Date());
            envio.setEstado("ENVIADO");
            return envioSIIRepository.save(envio);
        }
        return null;
    }

    /** Procesa la respuesta XML del SII */
    public EnvioSII procesarRespuesta(Long id, String xml) {
        EnvioSII envio = envioSIIRepository.findById(id).orElse(null);
        if (envio != null) {
            // En producción aquí se parsearía el XML real del SII
            if (xml != null && xml.contains("ACEPTADO")) {
                envio.setRespuestaCodigo("00");
                envio.setRespuestaDescripcion("Documento aceptado por el SII");
                envio.setEstado("ACEPTADO");
            } else {
                envio.setRespuestaCodigo("99");
                envio.setRespuestaDescripcion("Documento rechazado: " + xml);
                envio.setEstado("RECHAZADO");
            }
            return envioSIIRepository.save(envio);
        }
        return null;
    }

    /** Reintenta el envío del documento al SII */
    public EnvioSII reintentar(Long id) {
        EnvioSII envio = envioSIIRepository.findById(id).orElse(null);
        if (envio != null) {
            envio.setFechaEnvio(new Date());
            envio.setEstado("REINTENTANDO");
            envio.setReintentado(true);
            return envioSIIRepository.save(envio);
        }
        return null;
    }

    public List<EnvioSII> buscarReintentados() {
        return envioSIIRepository.findByReintentadoTrue();
    }
}
