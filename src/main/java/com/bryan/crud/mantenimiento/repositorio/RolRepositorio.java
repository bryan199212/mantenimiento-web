package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.RolEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * REPOSITORIO: Rol
 */
@Repository
public interface RolRepositorio extends JpaRepository<RolEntidad, Integer> {

    /** Busca un rol por nombre (ADMINISTRADOR, SUPERVISOR, PLANER, TECNICO). */
    Optional<RolEntidad> findByNombre(String nombre);
}
