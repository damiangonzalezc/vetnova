package com.vetnova.Ventas.controller;

import com.vetnova.Ventas.dto.PedidoRequestDTO;
import com.vetnova.Ventas.dto.PedidoResponseDTO;
import com.vetnova.Ventas.service.VentasService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ventas/pedidos")
@RequiredArgsConstructor
public class VentaController {

    private final VentasService ventasService;

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> crearPedido(@Valid @RequestBody PedidoRequestDTO request) {
        PedidoResponseDTO response = ventasService.procesarPedido(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
