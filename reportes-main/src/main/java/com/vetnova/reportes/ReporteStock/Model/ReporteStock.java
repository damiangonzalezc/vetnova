package com.vetnova.reportes.ReporteStock.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reportes_stock")
public class ReporteStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Referencia al Reporte padre
    @Column(nullable = false)
    private Long reporteId;

    @Column(nullable = false)
    private Integer productosConStockCritico;

    @Column(nullable = false)
    private Integer productosEnTransito;

    // sucursal -> cantidad de productos
    @ElementCollection
    @CollectionTable(name = "stock_por_sucursal", joinColumns = @JoinColumn(name = "reporte_stock_id"))
    @MapKeyColumn(name = "sucursal")
    @Column(name = "cantidad")
    private Map<String, Integer> stockPorSucursal;

    // producto -> movimiento reciente (cantidad)
    @ElementCollection
    @CollectionTable(name = "movimientos_recientes", joinColumns = @JoinColumn(name = "reporte_stock_id"))
    @MapKeyColumn(name = "producto")
    @Column(name = "movimiento")
    private Map<String, Integer> movimientosRecientes;
}
