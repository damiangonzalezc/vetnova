package com.vetnova.notificaciones.ConfiguracionAlerta.model;

import java.util.List;
import java.util.Map;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "configuracion_alerta")
public class ConfiguracionAlerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private Boolean activa;

    @Column(nullable = false)
    private Integer anticipacionHoras;

    @ElementCollection
    @CollectionTable(name = "canales_activos", joinColumns = @JoinColumn(name = "configuracion_id"))
    @Column(name = "canal")
    private List<String> canalesActivos;

    @Column(nullable = false)
    private String sucursal;
}
