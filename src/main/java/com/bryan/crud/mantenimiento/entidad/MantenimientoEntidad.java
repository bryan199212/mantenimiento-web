package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * ENTIDAD: Mantenimiento
 *
 * Registra cada mantenimiento (preventivo o correctivo) hecho a un motor.
 */
@Entity
@Table(name = "mantenimientos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MantenimientoEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mantenimiento")
    private Integer idMantenimiento;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_motor", nullable = false)
    private MotorEntidad motor;

    // --- Cabecera de la OT ---
    @Column(name = "numero_ot", length = 50)
    private String numeroOt;

    @Column(name = "fecha_reporte")
    private LocalDate fechaReporte;

    @Column(name = "tipo_mantenimiento", length = 100)
    private String tipoMantenimiento; // MONITOREO, PREVENTIVO, CORRECTIVO

    @Column(name = "tipo_actividad", length = 100)
    private String tipoActividad; // PROGRAMADO, NO PROGRAMADO

    @Column(name = "sistema", length = 100)
    private String sistema; // MAT DESGASTE, HIDRAULICO, etc.

    @Column(name = "tarea_mantenimiento", columnDefinition = "TEXT")
    private String tareaMantenimiento;

    @Column(name = "fecha_planificada")
    private LocalDateTime fechaPlanificada;

    @Column(name = "horas_mantenimiento")
    private BigDecimal horasMantenimiento;

    @Column(name = "estado_ot", length = 50)
    private String estadoOt; // ABIERTO, CERRADO, EN PROCESO

    @Column(name = "fecha_inicial_real")
    private LocalDateTime fechaInicialReal;

    @Column(name = "fecha_final_real")
    private LocalDateTime fechaFinalReal;

    @Column(name = "horas_reales")
    private BigDecimal horasReales;

    @Column(name = "horometro")
    private BigDecimal horometro;

    @Column(name = "requiere_parada")
    private Boolean requiereParada;

    @Column(name = "tecnico_lider", length = 150)
    private String tecnicoLider;

    @Column(name = "hr_mto_24")
    private BigDecimal hrMto24; // Horas de mantenimiento 24h

    // --- Detalles (Los campos que van en la tabla larga) ---
    @Column(name = "operaciones", columnDefinition = "TEXT")
    private String operaciones; // Aquí guardaremos el texto de los pasos

    @Column(name = "materiales", columnDefinition = "TEXT")
    private String materiales;

    @Column(name = "personal", columnDefinition = "TEXT")
    private String personal;

    @Column(name = "backlog_observaciones", columnDefinition = "TEXT")
    private String backlogObservaciones;

}
