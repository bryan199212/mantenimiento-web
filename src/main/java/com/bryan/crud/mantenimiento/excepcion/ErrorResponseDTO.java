package com.bryan.crud.mantenimiento.excepcion;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO DE RESPUESTA DE ERROR
 *
 * Estructura estándar para todos los errores de la API.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseDTO {

    private LocalDateTime timestamp;
    private Integer status;
    private String error;
    private String message;
    private String path;
}
