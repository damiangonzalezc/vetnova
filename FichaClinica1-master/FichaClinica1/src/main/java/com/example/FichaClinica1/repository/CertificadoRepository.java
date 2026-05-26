package com.example.FichaClinica1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.FichaClinica1.model.Certificado;

@Repository
public interface CertificadoRepository extends JpaRepository<Certificado, Long> {

}
