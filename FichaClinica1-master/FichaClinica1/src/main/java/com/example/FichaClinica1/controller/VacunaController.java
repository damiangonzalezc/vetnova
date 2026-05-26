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

import com.example.FichaClinica1.model.Vacuna;
import com.example.FichaClinica1.service.VacunaService;

@RestController
@RequestMapping("api/v1/vacunas")

public class VacunaController {

    @Autowired
    private VacunaService vacunaService;

    @PostMapping
    public Vacuna crear(@RequestBody Vacuna vacuna){
        return vacunaService.crear(vacuna);
    }

    @GetMapping
    public List<Vacuna> listar(){
        return vacunaService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        vacunaService.eliminar(id);
    }
}