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
@Table(name = "ofertas")

public class Oferta {

    @Id
    private Long id;

    private Long productoId;

    private Double descuento;

    private Date fechaInicio;

    private Date fechaFin;

    private Boolean activa;
}
