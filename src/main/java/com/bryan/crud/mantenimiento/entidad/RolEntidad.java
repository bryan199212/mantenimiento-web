package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;

/**
 * ENTIDAD: Rol
 *
 * Define los roles disponibles: ADMINISTRADOR, SUPERVISOR, PLANER, TECNICO.
 * Cada usuario tendrá UN solo rol.
 */
@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RolEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Integer idRol;

    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private String nombre;

}
