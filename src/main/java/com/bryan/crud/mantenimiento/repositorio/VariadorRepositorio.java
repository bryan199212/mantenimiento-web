package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.VariadorEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * REPOSITORIO: Variador
 */
@Repository
public interface VariadorRepositorio extends JpaRepository<VariadorEntidad, Integer> {

    /** Todos los variadores de un motor. */
    List<VariadorEntidad> findByMotor_IdMotor(Integer idMotor);

    /** Variadores por fabricante. */
    List<VariadorEntidad> findByFabricanteIgnoreCase(String fabricante);
}
