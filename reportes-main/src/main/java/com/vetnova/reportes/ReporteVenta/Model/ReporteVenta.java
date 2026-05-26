package com.vetnova.reportes.ReporteVenta.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reportes_venta")
public class ReporteVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Referencia al Reporte padre
    @Column(nullable = false)
    private Long reporteId;

    @Column(nullable = false)
    private Integer totalOrdenes;

    @Column(nullable = false)
    private Double montoTotal;

    @Column(nullable = false)
    private Integer productosVendidos;

    // producto -> cantidad vendida
    @ElementCollection
    @CollectionTable(name = "venta_por_producto", joinColumns = @JoinColumn(name = "reporte_venta_id"))
    @MapKeyColumn(name = "producto")
    @Column(name = "cantidad")
    private Map<String, Integer> ventaPorProducto;

    // periodo (ej: "2024-01") -> monto total
    @ElementCollection
    @CollectionTable(name = "venta_por_periodo", joinColumns = @JoinColumn(name = "reporte_venta_id"))
    @MapKeyColumn(name = "periodo")
    @Column(name = "monto")
    private Map<String, Double> ventaPorPeriodo;
}
