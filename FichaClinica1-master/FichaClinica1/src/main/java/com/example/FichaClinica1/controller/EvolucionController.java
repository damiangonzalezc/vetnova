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

import com.example.FichaClinica1.model.Evolucion;
import com.example.FichaClinica1.service.EvolucionService;

@RestController
@RequestMapping("api/v1/evoluciones")

public class EvolucionController {

    @Autowired
    private EvolucionService evolucionService;

    @PostMapping
    public Evolucion crear(@RequestBody Evolucion evolucion){
        return evolucionService.crear(evolucion);
    }

    @GetMapping
    public List<Evolucion> listar(){
        return evolucionService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        evolucionService.eliminar(id);
    }
}
