package com.example.Catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Catalogo.model.Producto;
import com.example.Catalogo.service.ProductoService;




@RestController
@RequestMapping("api/v1/productos")

public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @PostMapping
    public Producto crear(@RequestBody Producto producto){
        return productoService.crear(producto);
    }

    @GetMapping
    public List<Producto> listar(){
        return productoService.listar();
    }

    @PutMapping("/{id}/activar")
    public Producto activar(@PathVariable Long id){
        return productoService.activar(id);
    }

    @PutMapping("/{id}/desactivar")
    public Producto desactivar(@PathVariable Long id){
        return productoService.desactivar(id);
    }

    @PutMapping("/{id}/precio")
    public Producto actualizarPrecio(@PathVariable Long id,
                                     @RequestParam Double nuevoPrecio){

        return productoService.actualizarPrecio(id, nuevoPrecio);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        productoService.eliminar(id);
    }
}