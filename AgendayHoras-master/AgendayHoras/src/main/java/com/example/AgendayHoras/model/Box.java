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
@Table(name = "boxes")

public class Box {

    @Id
    private Long id;

    private String nombre;

    private String sucursal;

    private Boolean disponible;

    private String tipo;
}