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

import com.example.AgendayHoras.model.HistorialAgenda;
import com.example.AgendayHoras.service.HistorialAgendaService;

@RestController
@RequestMapping("api/v1/historial")

public class HistorialAgendaController {

    @Autowired
    private HistorialAgendaService historialAgendaService;

    @PostMapping
    public HistorialAgenda crear(@RequestBody HistorialAgenda historial){
        return historialAgendaService.crear(historial);
    }

    @GetMapping
    public List<HistorialAgenda> listar(){
        return historialAgendaService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        historialAgendaService.eliminar(id);
    }
}