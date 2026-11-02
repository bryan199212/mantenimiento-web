package com.bryan.crud.mantenimiento.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VibracionDTO {

    private Integer idVibracion;

    @NotNull(message = "El motor es obligatorio")
    private Integer idMotor;

    private String codigoEquipo;

    @NotNull(message = "La fecha de medición es obligatoria")
    private LocalDate fechaMedicion;

    private Integer rpm;
    private BigDecimal llHorizontal;
    private BigDecimal llVertical;
    private BigDecimal llAxial;
    private BigDecimal laHorizontal;
    private BigDecimal laVertical;
    private BigDecimal laAxial;
    private BigDecimal temperaturaMotor;

    private String observaciones;
}