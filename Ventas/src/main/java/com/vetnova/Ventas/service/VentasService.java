package com.vetnova.Ventas.service;

import com.vetnova.Ventas.client.InventarioClient;
import com.vetnova.Ventas.dto.*;
import com.vetnova.Ventas.entity.DetallePedido;
import com.vetnova.Ventas.entity.EstadoPedido;
import com.vetnova.Ventas.entity.Pedido;
import com.vetnova.Ventas.exception.InsufficientStockException;
import com.vetnova.Ventas.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class VentasService {

    private final PedidoRepository pedidoRepository;
    private final InventarioClient inventarioClient;

    @Transactional
    public PedidoResponseDTO procesarPedido(PedidoRequestDTO request) {
        log.info("Iniciando procesamiento de pedido para el cliente: {}", request.getIdCliente());

        // 1 & 2. Validar stock iterando detalles
        for (DetallePedidoDTO detalle : request.getDetalles()) {
            Integer stockDisponible = 0;
            try {
                stockDisponible = inventarioClient.getStock(detalle.getIdProducto());
            } catch (Exception e) {
                log.error("Fallo la comunicacion con el microservicio de inventario al verificar stock para el producto {}: {}", detalle.getIdProducto(), e.getMessage());
                throw e; 
            }

            if (stockDisponible == null || stockDisponible < detalle.getCantidad()) {
                throw new InsufficientStockException("Stock insuficiente para el producto ID: " + detalle.getIdProducto() + ". Disponible: " + (stockDisponible == null ? 0 : stockDisponible));
            }
        }

        // 3. Calcular subtotales y total
        BigDecimal total = BigDecimal.ZERO;
        Pedido pedido = Pedido.builder()
                .idCliente(request.getIdCliente())
                .fechaCreacion(LocalDateTime.now())
                .estado(EstadoPedido.PENDIENTE)
                .build();

        for (DetallePedidoDTO detalleDTO : request.getDetalles()) {
            BigDecimal subtotal = detalleDTO.getPrecioUnitario().multiply(BigDecimal.valueOf(detalleDTO.getCantidad()));
            total = total.add(subtotal);

            DetallePedido detalle = DetallePedido.builder()
                    .idProducto(detalleDTO.getIdProducto())
                    .cantidad(detalleDTO.getCantidad())
                    .precioUnitario(detalleDTO.getPrecioUnitario())
                    .subtotal(subtotal)
                    .build();

            pedido.addDetalle(detalle);
        }

        pedido.setTotal(total);

        // 4. Guardar el pedido
        Pedido pedidoGuardado = pedidoRepository.save(pedido);
        log.info("Pedido guardado exitosamente con ID: {}", pedidoGuardado.getId());

        // 5. Descontar stock fisico
        for (DetallePedidoDTO detalle : request.getDetalles()) {
            try {
                inventarioClient.descontarStock(MovimientoStockDTO.builder()
                        .idProducto(detalle.getIdProducto())
                        .cantidad(detalle.getCantidad())
                        .tipoMovimiento("SALIDA")
                        .build());
            } catch (Exception e) {
                log.error("Error al descontar stock para el producto {}: {}", detalle.getIdProducto(), e.getMessage());
                throw e;
            }
        }

        // Mapear respuesta
        List<DetallePedidoResponseDTO> detallesResponse = pedidoGuardado.getDetalles().stream()
                .map(d -> DetallePedidoResponseDTO.builder()
                        .idProducto(d.getIdProducto())
                        .cantidad(d.getCantidad())
                        .precioUnitario(d.getPrecioUnitario())
                        .subtotal(d.getSubtotal())
                        .build())
                .collect(Collectors.toList());

        return PedidoResponseDTO.builder()
                .id(pedidoGuardado.getId())
                .idCliente(pedidoGuardado.getIdCliente())
                .fechaCreacion(pedidoGuardado.getFechaCreacion())
                .total(pedidoGuardado.getTotal())
                .estado(pedidoGuardado.getEstado())
                .detalles(detallesResponse)
                .build();
    }
}
