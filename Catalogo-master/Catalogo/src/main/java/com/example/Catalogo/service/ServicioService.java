package com.example.Catalogo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Catalogo.model.Servicio;
import com.example.Catalogo.repository.ServicioRepository;



@Service
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    public Servicio crear(Servicio servicio){
        return servicioRepository.save(servicio);
    }

    public List<Servicio> listar(){
        return servicioRepository.findAll();
    }

    public Servicio activar(Long id){

        Servicio servicio = servicioRepository.findById(id).orElse(null);

        if(servicio != null){
            servicio.setActivo(true);
            return servicioRepository.save(servicio);
        }

        return null;
    }

    public Servicio desactivar(Long id){

        Servicio servicio = servicioRepository.findById(id).orElse(null);

        if(servicio != null){
            servicio.setActivo(false);
            return servicioRepository.save(servicio);
        }

        return null;
    }

    public Servicio actualizarPrecio(Long id, Double nuevoPrecio){

        Servicio servicio = servicioRepository.findById(id).orElse(null);

        if(servicio != null){
            servicio.setPrecio(nuevoPrecio);
            return servicioRepository.save(servicio);
        }

        return null;
    }

    public void eliminar(Long id){
        servicioRepository.deleteById(id);
    }
}