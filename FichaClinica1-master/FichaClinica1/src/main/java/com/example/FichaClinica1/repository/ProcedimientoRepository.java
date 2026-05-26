package com.example.FichaClinica1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.FichaClinica1.model.Procedimiento;

@Repository
public interface ProcedimientoRepository extends JpaRepository<Procedimiento, Long> {

}