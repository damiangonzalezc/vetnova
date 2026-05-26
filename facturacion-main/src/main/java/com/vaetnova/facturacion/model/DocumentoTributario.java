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
@Table(name = "documentos_tributarios")
public class DocumentoTributario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long ordenId;

    @Column(nullable = false)
    private Long clienteId;

    @Column(nullable = false, length = 50)
    private String tipo; // BOLETA, FACTURA, NOTA_CREDITO, etc.

    @Column(nullable = false, length = 20)
    private String folio;

    @Column(nullable = false)
    private Double neto;

    @Column(nullable = false)
    private Double iva;

    @Column(nullable = false)
    private Double total;

    @Column(length = 50)
    private String estadoSII; // PENDIENTE, ACEPTADO, RECHAZADO, ANULADO

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEmision;

    @Column(length = 20)
    private String rutEmisor;

    @Column(length = 100)
    private String sucursal;
}
