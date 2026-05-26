package com.example.AgendayHoras.model;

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
@Table(name = "bloque_agenda")

public class BloqueAgenda {

    @Id
    private Long id;

    private Long veterinarioId;

    private Long boxId;

    private Date fechaInicio;

    private Date fechaFin;

    private String motivo;

    private String tipo;
}
