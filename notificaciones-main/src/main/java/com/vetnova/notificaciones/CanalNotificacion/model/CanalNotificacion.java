package com.vetnova.notificaciones.CanalNotificacion.model;

import java.util.Map;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "canal_notificacion")
public class CanalNotificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private Boolean activo;

    @ElementCollection
    @CollectionTable(name = "canal_configuracion", joinColumns = @JoinColumn(name = "canal_id"))
    @MapKeyColumn(name = "clave")
    @Column(name = "valor")
    private Map<String, String> configuracion;

    @Column(nullable = false)
    private String sucursal;
}
