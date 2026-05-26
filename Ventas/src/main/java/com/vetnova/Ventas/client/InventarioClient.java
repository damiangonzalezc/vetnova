package com.vetnova.Ventas.client;

import com.vetnova.Ventas.dto.MovimientoStockDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "inventario-service", url = "${inventario.service.url:http://localhost:8083}")
public interface InventarioClient {

    @GetMapping("/api/v1/inventario/producto/{idProducto}/stock")
    Integer getStock(@PathVariable("idProducto") Long idProducto);

    @PutMapping("/api/v1/inventario/movimiento")
    void descontarStock(@RequestBody MovimientoStockDTO movimiento);
}
