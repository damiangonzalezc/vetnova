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
@Table(name = "evoluciones")

public class Evolucion {

    @Id
    private Long id;

    private Long fichaId;

    private Long veterinarioId;

    private Long citaId;

    private Date fecha;

    private String anamnesis;

    private String examenFisico;

    private String diagnostico;

    private String tratamiento;

    private String observaciones;
}