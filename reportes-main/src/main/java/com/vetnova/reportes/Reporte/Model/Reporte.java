package com.vetnova.reportes.Reporte.Model;

import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reportes")
public class Reporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tipo; // "ATENCION", "VENTA", "STOCK"

    @Column(nullable = false)
    private String sucursal;

    @Column(nullable = false)
    private LocalDate desde;

    @Column(nullable = false)
    private LocalDate hasta;

    private Long generadoPor; // ID del usuario que generó el reporte

    @Column(nullable = false)
    private LocalDate generadoEn;

    @Column(nullable = false)
    private String estado; // "PENDIENTE", "GENERADO", "EXPORTADO"
}
