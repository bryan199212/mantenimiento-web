package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ENTIDAD: Vibración
 *
 * Registra las mediciones de vibración del motor (LL = Lado Libre, LA = Lado Acople).
 *
 * Relación:
 *   - Una vibración pertenece a UN motor (@ManyToOne)
 */
@Entity
@Table(name = "vibraciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VibracionEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vibracion")
    private Integer idVibracion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_motor", nullable = false,
            foreignKey = @ForeignKey(name = "vibraciones_id_motor_fkey"))
    private MotorEntidad motor;

    @Column(name = "fecha_medicion", nullable = false)
    private LocalDate fechaMedicion;

    @Column(name = "rpm")
    private Integer rpm;

    // ---- Lado Libre (LL) ----
    @Column(name = "ll_horizontal", precision = 6, scale = 2)
    private BigDecimal llHorizontal;

    @Column(name = "ll_vertical", precision = 6, scale = 2)
    private BigDecimal llVertical;

    @Column(name = "ll_axial", precision = 6, scale = 2)
    private BigDecimal llAxial;

    // ---- Lado Acople (LA) ----
    @Column(name = "la_horizontal", precision = 6, scale = 2)
    private BigDecimal laHorizontal;

    @Column(name = "la_vertical", precision = 6, scale = 2)
    private BigDecimal laVertical;

    @Column(name = "la_axial", precision = 6, scale = 2)
    private BigDecimal laAxial;

    @Column(name = "temperatura_motor", precision = 5, scale = 2)
    private BigDecimal temperaturaMotor;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

}
