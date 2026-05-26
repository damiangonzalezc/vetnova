package com.example.FichaClinica1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FichaClinica1.model.Receta;
import com.example.FichaClinica1.repository.RecetaRepository;

@Service
public class RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;

    public Receta crear(Receta receta){
        return recetaRepository.save(receta);
    }

    public List<Receta> listar(){
        return recetaRepository.findAll();
    }

    public void eliminar(Long id){
        recetaRepository.deleteById(id);
    }
}