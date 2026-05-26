package com.vaetnova.facturacion.service;

import com.vaetnova.facturacion.model.Folio;
import com.vaetnova.facturacion.repository.FolioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class FolioService {

    @Autowired
    private FolioRepository folioRepository;

    // ─── CRUD ───────────────────────────────────────────────────────────────────

    public Folio crear(Folio folio) {
        folio.setFolioActual(folio.getFolioDesde());
        folio.setFoliosRestantes(folio.getFolioHasta() - folio.getFolioDesde() + 1);
        folio.setActivo(true);
        return folioRepository.save(folio);
    }

    public List<Folio> listar() {
        return folioRepository.findAll();
    }

    public Folio buscarPorId(Long id) {
        return folioRepository.findById(id).orElse(null);
    }

    public Folio modificar(Long id, Folio folio) {
        Folio existente = folioRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setSucursal(folio.getSucursal());
            existente.setTipoDocumento(folio.getTipoDocumento());
            existente.setFolioDesde(folio.getFolioDesde());
            existente.setFolioHasta(folio.getFolioHasta());
            existente.setFolioActual(folio.getFolioActual());
            existente.setFoliosRestantes(folio.getFoliosRestantes());
            existente.setActivo(folio.getActivo());
            return folioRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        folioRepository.deleteById(id);
    }

    // ─── CONSULTAS ───────────────────────────────────────────────────────────────

    public List<Folio> buscarPorSucursal(String sucursal) {
        return folioRepository.findBySucursal(sucursal);
    }

    public List<Folio> listarActivos() {
        return folioRepository.findByActivoTrue();
    }

    // ─── LÓGICA DE DOMINIO (del UML) ────────────────────────────────────────────

    /** Carga un rango de folios nuevo para una sucursal y tipo */
    public Folio cargar(Long id, Integer desde, Integer hasta) {
        Folio folio = folioRepository.findById(id).orElse(null);
        if (folio != null) {
            folio.setFolioDesde(desde);
            folio.setFolioHasta(hasta);
            folio.setFolioActual(desde);
            folio.setFoliosRestantes(hasta - desde + 1);
            folio.setActivo(true);
            return folioRepository.save(folio);
        }
        return null;
    }

    /** Obtiene el siguiente folio disponible e incrementa el contador */
    public Integer getSiguienteFolio(Long id) {
        Folio folio = folioRepository.findById(id).orElse(null);
        if (folio != null && folio.getFoliosRestantes() > 0) {
            Integer siguiente = folio.getFolioActual();
            folio.setFolioActual(siguiente + 1);
            folio.setFoliosRestantes(folio.getFoliosRestantes() - 1);
            if (folio.getFoliosRestantes() == 0) {
                folio.setActivo(false);
            }
            folioRepository.save(folio);
            return siguiente;
        }
        return null;
    }

    /** Verifica si el stock de folios está bajo (menos del 20% restante) */
    public boolean stockBajo(Long id) {
        Folio folio = folioRepository.findById(id).orElse(null);
        if (folio != null) {
            int capacidadTotal = folio.getFolioHasta() - folio.getFolioDesde() + 1;
            return folio.getFoliosRestantes() < (capacidadTotal * 0.20);
        }
        return false;
    }
}
