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
@Table(name = "anulaciones_documento")
public class AnulacionDocumento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long documentoId;

    @Column(nullable = false)
    private Long administradorId;

    @Column(nullable = false, length = 500)
    private String motivo;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;

    @Column(length = 50)
    private String estadoSII; // NOTIFICADO, PENDIENTE, ERROR
}
