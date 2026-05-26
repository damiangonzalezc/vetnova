package com.vetnova.notificaciones.ConfiguracionAlerta.repository;

import com.vetnova.notificaciones.ConfiguracionAlerta.model.ConfiguracionAlerta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConfiguracionAlertaRepository extends JpaRepository<ConfiguracionAlerta, Long> {
    List<ConfiguracionAlerta> findByTipo(String tipo);
    List<ConfiguracionAlerta> findBySucursal(String sucursal);
    List<ConfiguracionAlerta> findByActivaTrue();
}
