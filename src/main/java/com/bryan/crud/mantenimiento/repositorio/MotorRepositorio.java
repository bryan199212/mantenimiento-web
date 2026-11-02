package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.MotorEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORIO: Motor
 *
 * Métodos derivados del nombre:
 *   - findByCodigoEquipo(codigo) → WHERE codigo_equipo = ?
 *   - findByArea_IdArea(idArea) → WHERE id_area = ? (navega la relación)
 *   - findByEstadoOperativo(estado) → WHERE estado_operativo = ?
 *   - findByTieneVfdTrue() → WHERE tiene_vfd = true
 *   - findByMarcaIgnoreCase(marca) → WHERE LOWER(marca) = LOWER(?)
 *   - findByEquipoContainingIgnoreCase(texto) → WHERE LOWER(equipo) LIKE '%?%'
 */
@Repository
public interface MotorRepositorio extends JpaRepository<MotorEntidad, Integer>{

    /** Busca un motor por su código de equipo único. */
    Optional<MotorEntidad> findByCodigoEquipo(String codigoEquipo);

    /** ¿Existe un motor con ese código? */
    boolean existsByCodigoEquipo(String codigoEquipo);

    /** Lista todos los motores de un área específica. */
    List<MotorEntidad> findByArea_IdArea(Integer idArea);

    /** Lista motores filtrados por estado (OPERATIVO, MANTENIMIENTO, etc.). */
    List<MotorEntidad> findByEstadoOperativo(String estadoOperativo);

    /** Lista motores que tienen VFD (tiene_vfd = true). */
    List<MotorEntidad> findByTieneVfdTrue();

    /** Busca motores por marca (sin importar mayúsculas/minúsculas). */
    List<MotorEntidad> findByMarcaIgnoreCase(String marca);

    /** Busca motores cuyo nombre de equipo contenga un texto. */
    List<MotorEntidad> findByEquipoContainingIgnoreCase(String equipo);

}
