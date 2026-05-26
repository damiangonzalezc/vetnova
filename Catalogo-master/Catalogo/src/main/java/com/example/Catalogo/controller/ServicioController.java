package com.example.Catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Catalogo.model.Servicio;
import com.example.Catalogo.service.ServicioService;



@RestController
@RequestMapping("api/v1/servicios")

public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @PostMapping
    public Servicio crear(@RequestBody Servicio servicio){
        return servicioService.crear(servicio);
    }

    @GetMapping
    public List<Servicio> listar(){
        return servicioService.listar();
    }

    @PutMapping("/{id}/activar")
    public Servicio activar(@PathVariable Long id){
        return servicioService.activar(id);
    }

    @PutMapping("/{id}/desactivar")
    public Servicio desactivar(@PathVariable Long id){
        return servicioService.desactivar(id);
    }

    @PutMapping("/{id}/precio")
    public Servicio actualizarPrecio(@PathVariable Long id,
                                     @RequestParam Double nuevoPrecio){

        return servicioService.actualizarPrecio(id, nuevoPrecio);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        servicioService.eliminar(id);
    }
}