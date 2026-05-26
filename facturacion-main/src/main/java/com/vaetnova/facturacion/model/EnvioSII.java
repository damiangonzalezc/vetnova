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
@Table(name = "envios_sii")
public class EnvioSII {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long documentoId;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio;

    @Column(length = 20)
    private String respuestaCodigo;

    @Column(length = 500)
    private String respuestaDescripcion;

    @Column(length = 50)
    private String estado; // ENVIADO, ACEPTADO, RECHAZADO, REINTENTANDO

    @Column(nullable = false)
    private Boolean reintentado;
}
