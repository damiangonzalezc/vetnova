package com.example.FichaClinica1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.FichaClinica1.model.Certificado;
import com.example.FichaClinica1.service.CertificadoService;

@RestController
@RequestMapping("api/v1/certificados")

public class CertificadoController {

    @Autowired
    private CertificadoService certificadoService;

    @PostMapping
    public Certificado crear(@RequestBody Certificado certificado){
        return certificadoService.crear(certificado);
    }

    @GetMapping
    public List<Certificado> listar(){
        return certificadoService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        certificadoService.eliminar(id);
    }
}