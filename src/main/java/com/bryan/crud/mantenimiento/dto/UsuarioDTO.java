package com.bryan.crud.mantenimiento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * DTO: Usuario
 *
 * Se usa para listar y crear/editar usuarios.
 * El campo password solo se envía al crear o al cambiar contraseña.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDTO {

    private Integer idUsuario;

    @NotBlank(message = "El nombre completo es obligatorio")
    @Size(max = 150)
    private String nombreCompleto;

    @NotBlank(message = "El username es obligatorio")
    @Size(max = 50)
    private String username;

    /** Solo se envía al crear o al cambiar contraseña. NO se devuelve al frontend. */
    private String password;

    @NotNull(message = "El rol es obligatorio")
    private Integer idRol;

    private String nombreRol;  // Para mostrar

    private Boolean activo;
}