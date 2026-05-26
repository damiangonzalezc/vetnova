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
@Table(name = "vacunas")

public class Vacuna {

    @Id
    private Long id;

    private Long fichaId;

    private Long veterinarioId;

    private String nombre;

    private String lote;

    private Date fechaAplicacion;

    private Date fechaProximaDosis;

    private String observaciones;
}