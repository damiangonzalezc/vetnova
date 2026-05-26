package com.example.AgendayHoras.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AgendayHoras.model.DisponibilidadProfesional;
import com.example.AgendayHoras.repository.DisponibilidadProfesionalRepository;

@Service
public class DisponibilidadProfesionalService {

    @Autowired
    private DisponibilidadProfesionalRepository disponibilidadRepository;

    public DisponibilidadProfesional crear(DisponibilidadProfesional disponibilidad){
        return disponibilidadRepository.save(disponibilidad);
    }

    public List<DisponibilidadProfesional> listar(){
        return disponibilidadRepository.findAll();
    }

    public DisponibilidadProfesional activar(Long id){

        DisponibilidadProfesional disponibilidad =
                disponibilidadRepository.findById(id).orElse(null);

        if(disponibilidad != null){
            disponibilidad.setActiva(true);
            return disponibilidadRepository.save(disponibilidad);
        }

        return null;
    }

    public DisponibilidadProfesional desactivar(Long id){

        DisponibilidadProfesional disponibilidad =
                disponibilidadRepository.findById(id).orElse(null);

        if(disponibilidad != null){
            disponibilidad.setActiva(false);
            return disponibilidadRepository.save(disponibilidad);
        }

        return null;
    }

    public void eliminar(Long id){
        disponibilidadRepository.deleteById(id);
    }
}