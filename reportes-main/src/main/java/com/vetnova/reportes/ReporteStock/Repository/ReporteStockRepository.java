package com.vetnova.reportes.ReporteStock.Repository;

import com.vetnova.reportes.ReporteStock.Model.ReporteStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReporteStockRepository extends JpaRepository<ReporteStock, Long> {

    Optional<ReporteStock> findByReporteId(Long reporteId);
}
