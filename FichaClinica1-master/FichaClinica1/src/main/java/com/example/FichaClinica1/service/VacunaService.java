package com.example.FichaClinica1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FichaClinica1.model.Vacuna;
import com.example.FichaClinica1.repository.VacunaRepository;

@Service
public class VacunaService {

    @Autowired
    private VacunaRepository vacunaRepository;

    public Vacuna crear(Vacuna vacuna){
        return vacunaRepository.save(vacuna);
    }

    public List<Vacuna> listar(){
        return vacunaRepository.findAll();
    }

    public void eliminar(Long id){
        vacunaRepository.deleteById(id);
    }
}