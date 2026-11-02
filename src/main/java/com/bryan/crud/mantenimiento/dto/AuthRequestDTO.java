package com.bryan.crud.mantenimiento.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * DTO de entrada para el login.
 * El cliente envía: { "username": "admin", "password": "123456" }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequestDTO {

    @NotBlank(message = "El username es obligatorio")
    private String username;

    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
}