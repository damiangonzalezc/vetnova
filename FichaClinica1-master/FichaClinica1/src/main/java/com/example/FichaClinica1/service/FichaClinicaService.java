package com.example.FichaClinica1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FichaClinica1.model.FichaClinica;
import com.example.FichaClinica1.repository.FichaClinicaRepository;

@Service
public class FichaClinicaService {

    @Autowired
    private FichaClinicaRepository fichaClinicaRepository;

    public FichaClinica crear(FichaClinica fichaClinica){
        return fichaClinicaRepository.save(fichaClinica);
    }

    public List<FichaClinica> listar(){
        return fichaClinicaRepository.findAll();
    }

    public void eliminar(Long id){
        fichaClinicaRepository.deleteById(id);
    }
}