package com.example.Catalogo.model;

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
@Table(name = "servicios")

public class Servicio {

    @Id
    private Long id;

    private String nombre;

    private String descripcion;

    private Double precio;

    private Integer duracionMinutos;

    private Boolean activo;

    private Long categoriaId;
}