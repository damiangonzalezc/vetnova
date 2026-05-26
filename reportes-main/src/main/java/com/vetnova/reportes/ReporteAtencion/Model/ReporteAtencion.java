package com.vetnova.reportes.ReporteAtencion.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reportes_atencion")
public class ReporteAtencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Referencia al Reporte padre
    @Column(nullable = false)
    private Long reporteId;

    @Column(nullable = false)
    private Integer totalCitas;

    @Column(nullable = false)
    private Integer citasRealizadas;

    @Column(nullable = false)
    private Integer citasCanceladas;

    @Column(nullable = false)
    private Integer citasAusentes;

    // Mapa como JSON en columna de texto
    // veterinario -> cantidad de atenciones
    @ElementCollection
    @CollectionTable(name = "atencion_por_veterinario", joinColumns = @JoinColumn(name = "reporte_atencion_id"))
    @MapKeyColumn(name = "veterinario")
    @Column(name = "cantidad")
    private Map<String, Integer> atencionPorVeterinario;

    // servicio -> cantidad
    @ElementCollection
    @CollectionTable(name = "atencion_por_servicio", joinColumns = @JoinColumn(name = "reporte_atencion_id"))
    @MapKeyColumn(name = "servicio")
    @Column(name = "cantidad")
    private Map<String, Integer> atencionPorServicio;
}
