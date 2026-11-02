package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ENTIDAD: Megado
 *
 * Registra cada prueba de megado (aislamiento) hecha a un motor.
 *
 * Relación:
 *   - Un megado pertenece a UN motor (@ManyToOne)
 */
@Entity
@Table(name = "megados")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MegadoEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_megado")
    private Integer idMegado;

    /** FK: a qué motor pertenece este megado */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_motor", nullable = false,
            foreignKey = @ForeignKey(name = "megados_id_motor_fkey"))
    private MotorEntidad motor;

    @Column(name = "fecha_megado", nullable = false)
    private LocalDate fechaMegado;

    @Column(name = "voltaje_prueba", nullable = false)
    private Integer voltajePrueba;

    /** Medición Línea 1 - Tierra en Megaohmios */
    @Column(name = "l1_t_mohm", precision = 10, scale = 2)
    private BigDecimal l1TMohm;

    /** Medición Línea 2 - Tierra en Megaohmios */
    @Column(name = "l2_t_mohm", precision = 10, scale = 2)
    private BigDecimal l2TMohm;

    /** Medición Línea 3 - Tierra en Megaohmios */
    @Column(name = "l3_t_mohm", precision = 10, scale = 2)
    private BigDecimal l3TMohm;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

}
