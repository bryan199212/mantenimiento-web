package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * ENTIDAD: Motor
 *
 * Representa un motor eléctrico de la planta.
 *
 * Relaciones:
 *   - Un motor pertenece a UN área (@ManyToOne → AreaEntidad)
 *   - Un motor tiene MUCHOS megados (los maneja MegadoEntidad)
 *   - Un motor tiene MUCHAS vibraciones (los maneja VibracionEntidad)
 *   - Un motor tiene MUCHOS mantenimientos (los maneja MantenimientoEntidad)
 */
@Entity
@Table(name = "motores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MotorEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_motor")
    private Integer idMotor;

    /** FK: el área a la que pertenece el motor */
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_area", nullable = false,
            foreignKey = @ForeignKey(name = "motores_id_area_fkey"))
    private AreaEntidad area;

    /** Código único del equipo (ej: MOT-001) */
    @Column(name = "codigo_equipo", nullable = false, unique = true, length = 30)
    private String codigoEquipo;

    /** Nombre del equipo (ej: "Bomba centrífuga principal") */
    @Column(name = "equipo", nullable = false, length = 200)
    private String equipo;

    @Column(name = "marca", length = 100)
    private String marca;

    @Column(name = "modelo", length = 100)
    private String modelo;

    @Column(name = "potencia", length = 50)
    private String potencia;

    @Column(name = "potencia_kw", precision = 10, scale = 2)
    private BigDecimal potenciaKw;

    @Column(name = "voltaje", length = 50)
    private String voltaje;

    @Column(name = "amperaje", length = 100)
    private String amperaje;

    @Column(name = "rpm")
    private Integer rpm;

    @Column(name = "frecuencia_hz")
    private Integer frecuenciaHz = 60;

    @Column(name = "tiene_vfd")
    private Boolean tieneVfd = false;

    @Column(name = "fabricante_vfd", length = 100)
    private String fabricanteVfd;

    @Column(name = "modelo_vfd", length = 100)
    private String modeloVfd;

    @Column(name = "tipo_arranque", length = 100)
    private String tipoArranque;

    @Column(name = "estado_operativo", length = 30)
    private String estadoOperativo = "OPERATIVO";

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

}
