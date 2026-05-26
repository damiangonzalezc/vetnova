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
import org.springframework.web.bind.annotation.RestController;

import com.example.Catalogo.model.Oferta;
import com.example.Catalogo.service.OfertaService;



@RestController
@RequestMapping("api/v1/ofertas")

public class OfertaController {

    @Autowired
    private OfertaService ofertaService;

    @PostMapping
    public Oferta crear(@RequestBody Oferta oferta){
        return ofertaService.crear(oferta);
    }

    @GetMapping
    public List<Oferta> listar(){
        return ofertaService.listar();
    }

    @PutMapping("/{id}/activar")
    public Oferta activar(@PathVariable Long id){
        return ofertaService.activar(id);
    }

    @PutMapping("/{id}/desactivar")
    public Oferta desactivar(@PathVariable Long id){
        return ofertaService.desactivar(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        ofertaService.eliminar(id);
    }
}