package com.bryan.crud.mantenimiento.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VariadorDTO {

    private Integer idVfd;
    private Integer idMotor;        // Puede ser null
    private String codigoEquipo;    // Para mostrar

    private String fabricante;
    private String modelo;
    private BigDecimal potenciaHp;
    private String voltajeEntrada;
    private String voltajeSalida;
    private String observaciones;
}
