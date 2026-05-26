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
@Table(name = "procedimientos")

public class Procedimiento {

    @Id
    private Long id;

    private Long fichaId;

    private Long veterinarioId;

    private String tipo;

    private String descripcion;

    private Date fecha;

    private String resultado;
}