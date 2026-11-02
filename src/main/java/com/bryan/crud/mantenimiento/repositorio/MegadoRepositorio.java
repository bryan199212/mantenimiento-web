package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.MegadoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * REPOSITORIO: Megado
 */
@Repository
public interface MegadoRepositorio extends JpaRepository<MegadoEntidad, Integer> {

    /** Todos los megados de un motor específico, ordenados por fecha descendente. */
    List<MegadoEntidad> findByMotor_IdMotorOrderByFechaMegadoDesc(Integer idMotor);

    /** Todos los megados entre dos fechas. */
    List<MegadoEntidad> findByFechaMegadoBetween(LocalDate desde, LocalDate hasta);

    /** Todos los megados filtrados por voltaje de prueba. */
    List<MegadoEntidad> findByVoltajePrueba(Integer voltajePrueba);
}
