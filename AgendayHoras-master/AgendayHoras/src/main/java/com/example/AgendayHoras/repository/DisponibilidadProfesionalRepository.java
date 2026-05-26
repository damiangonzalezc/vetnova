package com.example.AgendayHoras.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.AgendayHoras.model.DisponibilidadProfesional;

@Repository
public interface DisponibilidadProfesionalRepository extends JpaRepository<DisponibilidadProfesional, Long> {

}