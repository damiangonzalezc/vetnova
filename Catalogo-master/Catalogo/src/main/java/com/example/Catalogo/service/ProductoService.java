package com.example.Catalogo.service;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Catalogo.model.Producto;
import com.example.Catalogo.repository.ProductoRepository;





@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto crear(Producto producto){
        return productoRepository.save(producto);
    }

    public List<Producto> listar(){
        return productoRepository.findAll();
    }

    public Producto activar(Long id){

        Producto producto = productoRepository.findById(id).orElse(null);

        if(producto != null){
            producto.setActivo(true);
            return productoRepository.save(producto);
        }

        return null;
    }

    public Producto desactivar(Long id){

        Producto producto = productoRepository.findById(id).orElse(null);

        if(producto != null){
            producto.setActivo(false);
            return productoRepository.save(producto);
        }

        return null;
    }

    public Producto actualizarPrecio(Long id, Double nuevoPrecio){

        Producto producto = productoRepository.findById(id).orElse(null);

        if(producto != null){
            producto.setPrecio(nuevoPrecio);
            producto.setFechaActualizacion(new Date(id));

            return productoRepository.save(producto);
        }

        return null;
    }

    public void eliminar(Long id){
        productoRepository.deleteById(id);
    }
}
