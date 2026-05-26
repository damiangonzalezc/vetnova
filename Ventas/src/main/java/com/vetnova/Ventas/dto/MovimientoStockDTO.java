package com.vetnova.Ventas.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MovimientoStockDTO {
    private Long idProducto;
    private Integer cantidad;
    private String tipoMovimiento;
}
