package com.example.AgendayHoras.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.AgendayHoras.model.HistorialAgenda;

@Repository
public interface HistorialAgendaRepository extends JpaRepository<HistorialAgenda, Long> {

}