package com.example.Catalogo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.Catalogo.model.Oferta;
import com.example.Catalogo.repository.OfertaRepository;

@Service
public class OfertaService {

    @Autowired
    private OfertaRepository ofertaRepository;

    public Oferta crear(Oferta oferta){
        return ofertaRepository.save(oferta);
    }

    public List<Oferta> listar(){
        return ofertaRepository.findAll();
    }

    public Oferta activar(Long id){

        Oferta oferta = ofertaRepository.findById(id).orElse(null);

        if(oferta != null){
            oferta.setActiva(true);
            return ofertaRepository.save(oferta);
        }

        return null;
    }

    public Oferta desactivar(Long id){

        Oferta oferta = ofertaRepository.findById(id).orElse(null);

        if(oferta != null){
            oferta.setActiva(false);
            return ofertaRepository.save(oferta);
        }

        return null;
    }

    public void eliminar(Long id){
        ofertaRepository.deleteById(id);
    }
}