package com.example.AgendayHoras.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AgendayHoras.model.DisponibilidadProfesional;
import com.example.AgendayHoras.service.DisponibilidadProfesionalService;

    
@RestController
@RequestMapping("api/v1/disponibilidad")

public class DisponibilidadProfesionalController {

    @Autowired
    private DisponibilidadProfesionalService disponibilidadService;

    @PostMapping
    public DisponibilidadProfesional crear(
            @RequestBody DisponibilidadProfesional disponibilidad){

        return disponibilidadService.crear(disponibilidad);
    }

    @GetMapping
    public List<DisponibilidadProfesional> listar(){
        return disponibilidadService.listar();
    }

    @PutMapping("/{id}/activar")
    public DisponibilidadProfesional activar(@PathVariable Long id){
        return disponibilidadService.activar(id);
    }

    @PutMapping("/{id}/desactivar")
    public DisponibilidadProfesional desactivar(@PathVariable Long id){
        return disponibilidadService.desactivar(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        disponibilidadService.eliminar(id);
    }
}
