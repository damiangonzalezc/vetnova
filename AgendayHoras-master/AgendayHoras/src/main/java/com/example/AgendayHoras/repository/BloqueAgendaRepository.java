package com.example.AgendayHoras.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.AgendayHoras.model.BloqueAgenda;

@Repository
public interface BloqueAgendaRepository extends JpaRepository<BloqueAgenda, Long> {

}