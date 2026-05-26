package com.example.AgendayHoras.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.AgendayHoras.model.Cita;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

}
