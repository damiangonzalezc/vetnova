package com.example.AgendayHoras.service;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AgendayHoras.model.Cita;
import com.example.AgendayHoras.repository.CitaRepository;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    public Cita crear(Cita cita){
        return citaRepository.save(cita);
    }

    public List<Cita> listar(){
        return citaRepository.findAll();
    }

    public Cita confirmar(Long id){

        Cita cita = citaRepository.findById(id).orElse(null);

        if(cita != null){
            cita.setEstado("CONFIRMADA");
            return citaRepository.save(cita);
        }

        return null;
    }

    public Cita reprogramar(Long id, Date nuevaFecha){

        Cita cita = citaRepository.findById(id).orElse(null);

        if(cita != null){
            cita.setFechaHora(nuevaFecha);
            return citaRepository.save(cita);
        }

        return null;
    }

    public Cita cancelar(Long id, String motivo){

        Cita cita = citaRepository.findById(id).orElse(null);

        if(cita != null){
            cita.setEstado("CANCELADA");
            return citaRepository.save(cita);
        }

        return null;
    }

    public Cita registrarAsistencia(Long id){

        Cita cita = citaRepository.findById(id).orElse(null);

        if(cita != null){
            cita.setEstado("ASISTIO");
            return citaRepository.save(cita);
        }

        return null;
    }

    public Cita marcarAusente(Long id){

        Cita cita = citaRepository.findById(id).orElse(null);

        if(cita != null){
            cita.setEstado("AUSENTE");
            return citaRepository.save(cita);
        }

        return null;
    }
}
