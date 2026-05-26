package com.example.AgendayHoras.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AgendayHoras.model.BloqueAgenda;
import com.example.AgendayHoras.repository.BloqueAgendaRepository;

@Service
public class BloqueAgendaService {

    @Autowired
    private BloqueAgendaRepository bloqueAgendaRepository;

    public BloqueAgenda crear(BloqueAgenda bloque){
        return bloqueAgendaRepository.save(bloque);
    }

    public List<BloqueAgenda> listar(){
        return bloqueAgendaRepository.findAll();
    }

    public void eliminar(Long id){
        bloqueAgendaRepository.deleteById(id);
    }
}