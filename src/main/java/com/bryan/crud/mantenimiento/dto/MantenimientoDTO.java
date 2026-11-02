package com.bryan.crud.mantenimiento.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MantenimientoDTO {

    private Integer idMantenimiento;

    @NotNull(message = "El motor es obligatorio")
    private Integer idMotor;

    private String codigoEquipo; // Solo para mostrar

    // --- Cabecera de la OT ---
    private String numeroOt;
    private LocalDate fechaReporte;
    private String tipoMantenimiento;
    private String tipoActividad;
    private String sistema;
    private String tareaMantenimiento;
    private LocalDateTime fechaPlanificada;
    private BigDecimal horasMantenimiento;
    private String estadoOt;
    private LocalDateTime fechaInicialReal;
    private LocalDateTime fechaFinalReal;
    private BigDecimal horasReales;
    private BigDecimal horometro;
    private Boolean requiereParada;
    private String tecnicoLider;
    private BigDecimal hrMto24;

    // --- Detalles ---
    private String operaciones;
    private String materiales;
    private String personal;
    private String backlogObservaciones;
}