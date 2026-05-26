package com.example.FichaClinica1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FichaClinica1.model.Certificado;
import com.example.FichaClinica1.repository.CertificadoRepository;

@Service
public class CertificadoService {

    @Autowired
    private CertificadoRepository certificadoRepository;

    public Certificado crear(Certificado certificado){
        return certificadoRepository.save(certificado);
    }

    public List<Certificado> listar(){
        return certificadoRepository.findAll();
    }

    public void eliminar(Long id){
        certificadoRepository.deleteById(id);
    }
}