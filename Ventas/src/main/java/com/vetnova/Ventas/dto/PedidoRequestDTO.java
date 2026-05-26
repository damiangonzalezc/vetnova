package com.vetnova.Ventas.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class PedidoRequestDTO {
    @NotNull(message = "El idCliente no puede ser nulo")
    private Long idCliente;

    @NotEmpty(message = "La lista de detalles no puede estar vacía")
    @Valid
    private List<DetallePedidoDTO> detalles;
}
