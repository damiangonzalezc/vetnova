package com.example.AgendayHoras.controller;

import java.util.List;

import com.example.AgendayHoras.model.Box;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AgendayHoras.service.BoxService;

@RestController
@RequestMapping("api/v1/boxes")

public class BoxController {

    @Autowired
    private BoxService boxService;

    @PostMapping
    public Box crear(@RequestBody Box box){
        return boxService.crear(box);
    }

    @GetMapping
    public List<Box> listar(){
        return boxService.listar();
    }

    @PutMapping("/{id}/reservar")
    public Box reservar(@PathVariable Long id){
        return boxService.reservar(id);
    }

    @PutMapping("/{id}/liberar")
    public Box liberar(@PathVariable Long id){
        return boxService.liberar(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        boxService.eliminar(id);
    }
}