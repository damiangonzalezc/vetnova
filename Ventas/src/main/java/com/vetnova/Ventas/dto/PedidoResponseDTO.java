package com.vetnova.Ventas.dto;

import com.vetnova.Ventas.entity.EstadoPedido;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class PedidoResponseDTO {
    private Long id;
    private Long idCliente;
    private LocalDateTime fechaCreacion;
    private BigDecimal total;
    private EstadoPedido estado;
    private List<DetallePedidoResponseDTO> detalles;
}
