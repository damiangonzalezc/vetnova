package com.vetnova.notificaciones.HistorialMensaje.model;

import java.util.Date;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "historial_mensaje")
public class HistorialMensaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long notificacionId;

    @Column(nullable = false)
    private Long destinatarioId;

    @Column(nullable = false)
    private String canal;

    @Column(nullable = false)
    private String motivo;

    @Column(nullable = false)
    private String estado;

    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    @Column(columnDefinition = "TEXT")
    private String detalle;
}
