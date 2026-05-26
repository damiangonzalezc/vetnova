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
@Table(name = "historial_agenda")

public class HistorialAgenda {

    @Id
    private Long id;

    private Long citaId;

    private Long mascotaId;

    private Long clienteId;

    private Date fecha;

    private String estado;

    private String servicio;
}
