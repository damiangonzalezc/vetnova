package com.vaetnova.facturacion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reportes_tributarios")
public class ReporteTributario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String sucursal;

    @Column(nullable = false, length = 20)
    private String periodo; // Ej: "2024-01", "2024-02"

    @Column(nullable = false)
    private Integer totalDocumentos;

    @Column(nullable = false)
    private Double montoNeto;

    @Column(nullable = false)
    private Double montoIva;

    @Column(nullable = false)
    private Double montoTotal;

    @Temporal(TemporalType.TIMESTAMP)
    private Date generadoEn;
}
