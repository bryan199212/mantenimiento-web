package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.UsuarioEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORIO: Usuario
 *
 * Spring Security llamará a findByUsername() durante el login
 * para cargar el usuario y validar su contraseña.
 */
@Repository
public interface UsuarioRepositorio extends JpaRepository<UsuarioEntidad, Integer> {

    /** Busca un usuario por su nombre de usuario (usado por el login). */
    Optional<UsuarioEntidad> findByUsername(String username);

    /** ¿Existe un usuario con ese username? */
    boolean existsByUsername(String username);

    /** Lista usuarios activos o inactivos. */
    List<UsuarioEntidad> findByActivo(Boolean activo);

    /** Lista usuarios por rol. */
    List<UsuarioEntidad> findByRol_IdRol(Integer idRol);
}