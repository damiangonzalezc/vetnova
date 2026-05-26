package com.vetnova.notificaciones.Notificacion.model;

import java.util.Date;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "notificacion")
public class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long destinatarioId;

    @Column(nullable = false)
    private String tipoDestinatario;

    @Column(nullable = false)
    private String canal;

    @Column(nullable = false)
    private String motivo;

    @Column(nullable = false)
    private String asunto;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String mensaje;

    @Column(nullable = false)
    private String estado;

    @Column
    private Date programadaPara;

    @Column
    private Date enviadaEn;

    @Column(nullable = false)
    private Integer intentos = 0;
}
