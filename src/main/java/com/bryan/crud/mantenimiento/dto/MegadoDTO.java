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
public class MegadoDTO {

    private Integer idMegado;

    @NotNull(message = "El motor es obligatorio")
    private Integer idMotor;

    private String codigoEquipo;  // Para mostrar

    @NotNull(message = "La fecha del megado es obligatoria")
    private LocalDate fechaMegado;

    @NotNull(message = "El voltaje de prueba es obligatorio")
    private Integer voltajePrueba;

    private BigDecimal l1TMohm;
    private BigDecimal l2TMohm;
    private BigDecimal l3TMohm;

    private String observaciones;
}