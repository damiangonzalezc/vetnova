package com.vaetnova.facturacion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "folios")
public class Folio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String sucursal;

    @Column(nullable = false, length = 50)
    private String tipoDocumento; // BOLETA, FACTURA, NOTA_CREDITO, etc.

    @Column(nullable = false)
    private Integer folioDesde;

    @Column(nullable = false)
    private Integer folioHasta;

    @Column(nullable = false)
    private Integer folioActual;

    @Column(nullable = false)
    private Integer foliosRestantes;

    @Column(nullable = false)
    private Boolean activo;
}
