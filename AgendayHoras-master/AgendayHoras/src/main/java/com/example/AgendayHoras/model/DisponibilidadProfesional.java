package com.example.AgendayHoras.model;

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
@Table(name = "disponibilidad_profesional")

public class DisponibilidadProfesional {

    @Id
    private Long id;

    private Long veterinarioId;

    private String diaSemana;

    private String horaInicio;

    private String horaFin;

    private String sucursal;

    private Boolean activa;

    
}