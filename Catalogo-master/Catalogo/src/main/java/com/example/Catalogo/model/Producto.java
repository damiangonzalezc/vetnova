package com.example.Catalogo.model;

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
@Table(name = "productos")

public class Producto {

    @Id
    private Long id;

    private String nombre;

    private String descripcion;

    private Double precio;

    private Boolean activo;

    private Long categoriaId;

    private String imagenUrl;

    private Date fechaActualizacion;
}