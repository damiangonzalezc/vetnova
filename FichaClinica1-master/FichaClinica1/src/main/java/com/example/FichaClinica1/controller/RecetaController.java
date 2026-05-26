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

import com.example.FichaClinica1.model.Receta;
import com.example.FichaClinica1.service.RecetaService;

@RestController
@RequestMapping("api/v1/recetas")

public class RecetaController {

    @Autowired
    private RecetaService recetaService;

    @PostMapping
    public Receta crear(@RequestBody Receta receta){
        return recetaService.crear(receta);
    }

    @GetMapping
    public List<Receta> listar(){
        return recetaService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        recetaService.eliminar(id);
    }
}