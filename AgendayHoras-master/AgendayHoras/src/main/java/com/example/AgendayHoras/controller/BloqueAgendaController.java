package com.example.AgendayHoras.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AgendayHoras.model.BloqueAgenda;
import com.example.AgendayHoras.service.BloqueAgendaService;

@RestController
@RequestMapping("api/v1/bloques")

public class BloqueAgendaController {

    @Autowired
    private BloqueAgendaService bloqueAgendaService;

    @PostMapping
    public BloqueAgenda crear(@RequestBody BloqueAgenda bloque){
        return bloqueAgendaService.crear(bloque);
    }

    @GetMapping
    public List<BloqueAgenda> listar(){
        return bloqueAgendaService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        bloqueAgendaService.eliminar(id);
    }
}