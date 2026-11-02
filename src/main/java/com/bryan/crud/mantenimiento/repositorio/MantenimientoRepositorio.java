package com.bryan.crud.mantenimiento.repositorio;

import com.bryan.crud.mantenimiento.entidad.MantenimientoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * REPOSITORIO: Mantenimiento
 */
@Repository
public interface MantenimientoRepositorio extends JpaRepository<MantenimientoEntidad, Integer> {

    /** Todos los mantenimientos de un motor, ordenados por fecha de reporte descendente. */
    List<MantenimientoEntidad> findByMotor_IdMotorOrderByFechaReporteDesc(Integer idMotor);

    /** Mantenimientos entre dos fechas de reporte. */
    List<MantenimientoEntidad> findByFechaReporteBetween(LocalDate desde, LocalDate hasta);
}