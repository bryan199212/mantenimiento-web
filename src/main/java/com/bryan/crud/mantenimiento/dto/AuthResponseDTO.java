package com.bryan.crud.mantenimiento.dto;

import lombok.*;

/**
 * DTO de salida del login.
 * Devuelve el token JWT y los datos del usuario.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {
    private String token;
    private String username;
    private String nombreCompleto;
    private String rol;
}