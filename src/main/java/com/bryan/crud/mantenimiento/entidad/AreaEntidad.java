package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * ENTIDAD: Área
 *
 * Representa las áreas de la planta minera (Chancado, Molienda, etc.)
 *
 * Relación:
 *   - Un área tiene MUCHOS motores (1:N)
 *   - Pero NO guardamos la lista de motores aquí para evitar ciclos.
 *     La relación la maneja MotorEntidad con @ManyToOne.
 */
@Entity
@Table(name = "areas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AreaEntidad {

    /** Clave primaria: id_area (autogenerada con secuencia) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_area")
    private Integer idArea;

    /** Nombre del área. No puede repetirse y es obligatorio. */
    @Column(name = "nombre_area", nullable = false, unique = true, length = 100)
    private String nombreArea;

}
