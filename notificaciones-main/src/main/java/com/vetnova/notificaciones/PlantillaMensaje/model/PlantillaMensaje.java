package com.vetnova.notificaciones.PlantillaMensaje.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "plantilla_mensaje")
public class PlantillaMensaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String motivo;

    @Column(nullable = false)
    private String canal;

    @Column(nullable = false)
    private String asunto;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String cuerpo;

    @ElementCollection
    @CollectionTable(name = "plantilla_variables", joinColumns = @JoinColumn(name = "plantilla_id"))
    @Column(name = "variable")
    private List<String> variablesRequeridas;

    @Column(nullable = false)
    private Boolean activa;
}
