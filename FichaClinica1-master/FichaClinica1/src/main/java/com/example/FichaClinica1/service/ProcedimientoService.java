package com.example.FichaClinica1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FichaClinica1.model.Procedimiento;
import com.example.FichaClinica1.repository.ProcedimientoRepository;

@Service
public class ProcedimientoService {

    @Autowired
    private ProcedimientoRepository procedimientoRepository;

    public Procedimiento crear(Procedimiento procedimiento){
        return procedimientoRepository.save(procedimiento);
    }

    public List<Procedimiento> listar(){
        return procedimientoRepository.findAll();
    }

    public void eliminar(Long id){
        procedimientoRepository.deleteById(id);
    }
}