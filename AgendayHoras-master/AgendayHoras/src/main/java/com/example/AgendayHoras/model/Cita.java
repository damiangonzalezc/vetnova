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
@Table(name = "citas")

public class Cita {

    @Id
    private Long id;

    private Long clienteId;

    private Long mascotaId;

    private Long veterinarioId;

    private Long boxId;

    private String sucursal;

    private String servicio;

    private Date fechaHora;

    private Integer duracionMin;

    private String estado;

    private String canal;

}
