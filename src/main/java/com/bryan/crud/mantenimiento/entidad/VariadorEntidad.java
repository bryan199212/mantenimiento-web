package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * ENTIDAD: Variador
 *
 * Registra los variadores de frecuencia (VFD) que controlan a un motor.
 *
 * Nota: un motor puede tener VARIOS variadores (por ejemplo si se reemplaza),
 *       por eso la FK puede quedar en NULL si el variador aún no está asignado.
 */
@Entity
@Table(name = "variadores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VariadorEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vfd")
    private Integer idVfd;

    /** FK opcional: puede estar vacío si el variador aún no se asigna a un motor */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_motor",
            foreignKey = @ForeignKey(name = "variadores_id_motor_fkey"))
    private MotorEntidad motor;

    @Column(name = "fabricante", length = 100)
    private String fabricante;

    @Column(name = "modelo", length = 100)
    private String modelo;

    @Column(name = "potencia_hp", precision = 10, scale = 2)
    private BigDecimal potenciaHp;

    @Column(name = "voltaje_entrada", length = 50)
    private String voltajeEntrada;

    @Column(name = "voltaje_salida", length = 50)
    private String voltajeSalida;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
}


