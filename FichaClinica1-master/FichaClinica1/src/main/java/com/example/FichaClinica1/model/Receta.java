package com.example.FichaClinica1.model;

import java.sql.Date;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "recetas")

public class Receta {

    @Id
    private Long id;

    private Long fichaId;

    private Long veterinarioId;

    private Long mascotaId;

    private String medicamentos;

    private String dosis;

    private String frecuencia;

    private String duracion;

    private String indicaciones;

    private Date fechaEmision;
}
