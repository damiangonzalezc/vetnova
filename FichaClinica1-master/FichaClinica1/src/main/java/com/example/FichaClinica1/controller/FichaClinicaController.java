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

import com.example.FichaClinica1.model.FichaClinica;
import com.example.FichaClinica1.service.FichaClinicaService;

@RestController
@RequestMapping("api/v1/fichas")

public class FichaClinicaController {

    @Autowired
    private FichaClinicaService fichaClinicaService;

    @PostMapping
    public FichaClinica crear(@RequestBody FichaClinica fichaClinica){
        return fichaClinicaService.crear(fichaClinica);
    }

    @GetMapping
    public List<FichaClinica> listar(){
        return fichaClinicaService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        fichaClinicaService.eliminar(id);
    }
}
