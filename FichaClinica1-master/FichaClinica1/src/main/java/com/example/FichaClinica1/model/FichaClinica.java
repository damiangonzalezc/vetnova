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
@Table(name = "fichas_clinicas")

public class FichaClinica {

    @Id
    private Long id;

    private Long mascotaId;

    private Date fechaCreacion;

    private String observacionesGenerales;
}