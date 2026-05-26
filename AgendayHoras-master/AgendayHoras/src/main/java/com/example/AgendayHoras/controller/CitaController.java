package com.example.AgendayHoras.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.AgendayHoras.model.Cita;
import com.example.AgendayHoras.service.CitaService;

@RestController
@RequestMapping("api/v1/citas")

public class CitaController {

    @Autowired
    private CitaService citaService;

    @PostMapping
    public Cita crear(@RequestBody Cita cita){
        return citaService.crear(cita);
    }

    @GetMapping
    public List<Cita> listar(){
        return citaService.listar();
    }

    @PutMapping("/{id}/confirmar")
    public Cita confirmar(@PathVariable Long id){
        return citaService.confirmar(id);
    }

    @PutMapping("/{id}/reprogramar")
    public Cita reprogramar(@PathVariable Long id,
                            @RequestParam Date nuevaFecha){

        return citaService.reprogramar(id, nuevaFecha);
    }

    @PutMapping("/{id}/cancelar")
    public Cita cancelar(@PathVariable Long id,
                         @RequestParam String motivo){

        return citaService.cancelar(id, motivo);
    }

    @PutMapping("/{id}/asistencia")
    public Cita registrarAsistencia(@PathVariable Long id){
        return citaService.registrarAsistencia(id);
    }

    @PutMapping("/{id}/ausente")
    public Cita marcarAusente(@PathVariable Long id){
        return citaService.marcarAusente(id);
    }
}