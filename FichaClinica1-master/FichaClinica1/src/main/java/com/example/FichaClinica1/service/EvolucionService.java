package com.example.FichaClinica1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FichaClinica1.model.Evolucion;
import com.example.FichaClinica1.repository.EvolucionRepository;

@Service
public class EvolucionService {

    @Autowired
    private EvolucionRepository evolucionRepository;

    public Evolucion crear(Evolucion evolucion){
        return evolucionRepository.save(evolucion);
    }

    public List<Evolucion> listar(){
        return evolucionRepository.findAll();
    }

    public void eliminar(Long id){
        evolucionRepository.deleteById(id);
    }
}