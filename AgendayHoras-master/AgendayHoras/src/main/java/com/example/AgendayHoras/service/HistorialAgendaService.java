package com.example.AgendayHoras.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AgendayHoras.model.HistorialAgenda;
import com.example.AgendayHoras.repository.HistorialAgendaRepository;

@Service
public class HistorialAgendaService {

    @Autowired
    private HistorialAgendaRepository historialAgendaRepository;

    public HistorialAgenda crear(HistorialAgenda historial){
        return historialAgendaRepository.save(historial);
    }

    public List<HistorialAgenda> listar(){
        return historialAgendaRepository.findAll();
    }

    public void eliminar(Long id){
        historialAgendaRepository.deleteById(id);
    }
}