package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.VibracionEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * REPOSITORIO: Vibración
 */
@Repository
public interface VibracionRepositorio extends JpaRepository<VibracionEntidad, Integer> {

    /** Todas las vibraciones de un motor, ordenadas por fecha descendente. */
    List<VibracionEntidad> findByMotor_IdMotorOrderByFechaMedicionDesc(Integer idMotor);

    /** Vibraciones entre dos fechas. */
    List<VibracionEntidad> findByFechaMedicionBetween(LocalDate desde, LocalDate hasta);

    /** Vibraciones filtradas por RPM. */
    List<VibracionEntidad> findByRpm(Integer rpm);
}