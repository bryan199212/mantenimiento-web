package com.bryan.crud.mantenimiento.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolDTO {
    private Integer idRol;
    private String nombre;
}