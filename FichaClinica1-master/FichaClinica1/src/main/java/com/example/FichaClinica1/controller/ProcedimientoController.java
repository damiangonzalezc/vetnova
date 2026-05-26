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

import com.example.FichaClinica1.model.Procedimiento;
import com.example.FichaClinica1.service.ProcedimientoService;

@RestController
@RequestMapping("api/v1/procedimientos")

public class ProcedimientoController {

    @Autowired
    private ProcedimientoService procedimientoService;

    @PostMapping
    public Procedimiento crear(@RequestBody Procedimiento procedimiento){
        return procedimientoService.crear(procedimiento);
    }

    @GetMapping
    public List<Procedimiento> listar(){
        return procedimientoService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        procedimientoService.eliminar(id);
    }
}