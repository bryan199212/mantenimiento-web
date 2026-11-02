package com.bryan.crud.mantenimiento.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * DTO: Motor
 *
 * Para crear/actualizar motores. Incluye idArea y nombreArea para
 * que el frontend pueda mostrar el nombre sin hacer otra llamada.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MotorDTO {

    private Integer idMotor;

    @NotNull(message = "El área es obligatoria")
    private Integer idArea;

    private String nombreArea;  // Solo para mostrar al frontend

    @NotBlank(message = "El código de equipo es obligatorio")
    @Size(max = 30)
    private String codigoEquipo;

    @NotBlank(message = "El nombre del equipo es obligatorio")
    @Size(max = 200)
    private String equipo;

    @Size(max = 100)
    private String marca;

    @Size(max = 100)
    private String modelo;

    @Size(max = 50)
    private String potencia;

    private BigDecimal potenciaKw;

    @Size(max = 50)
    private String voltaje;

    @Size(max = 100)
    private String amperaje;

    private Integer rpm;
    private Integer frecuenciaHz;
    private Boolean tieneVfd;

    @Size(max = 100)
    private String fabricanteVfd;

    @Size(max = 100)
    private String modeloVfd;

    @Size(max = 100)
    private String tipoArranque;

    @Size(max = 30)
    private String estadoOperativo;

    private String observaciones;
}