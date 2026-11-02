package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.AreaEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * REPOSITORIO: Área
 *
 * Extiende JpaRepository<Área, Integer>:
 *   - El primer genérico (AreaEntidad) es la tabla
 *   - El segundo genérico (Integer) es el tipo de la PK
 *
 * Métodos personalizados:
 *   - findByNombreArea(nombre) → SELECT * FROM areas WHERE nombre_area = ?
 *   - existsByNombreArea(nombre) → SELECT COUNT(*) > 0 FROM areas WHERE nombre_area = ?
 */
@Repository
public interface AreaRepositorio extends JpaRepository<AreaEntidad, Integer>{

    /** Busca un área por su nombre exacto. */
    Optional<AreaEntidad> findByNombreArea(String nombreArea);

    /** Verifica si ya existe un área con ese nombre. */
    boolean existsByNombreArea(String nombreArea);

}
