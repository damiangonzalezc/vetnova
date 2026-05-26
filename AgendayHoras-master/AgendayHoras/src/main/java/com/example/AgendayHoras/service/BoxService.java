package com.example.AgendayHoras.service;

import java.util.List;

import com.example.AgendayHoras.model.Box;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AgendayHoras.repository.BoxRepository;

@Service
public class BoxService {

    @Autowired
    private BoxRepository boxRepository;

    public Box crear(Box box){
        return boxRepository.save(box);
    }

    public List<Box> listar(){
        return boxRepository.findAll();
    }

    public Box reservar(Long id){

        Box box = boxRepository.findById(id).orElse(null);

        if(box != null){
            box.setDisponible(false);
            return boxRepository.save(box);
        }

        return null;
    }

    public Box liberar(Long id){

        Box box = boxRepository.findById(id).orElse(null);

        if(box != null){
            box.setDisponible(true);
            return boxRepository.save(box);
        }

        return null;
    }

    public void eliminar(Long id){
        boxRepository.deleteById(id);
    }
}