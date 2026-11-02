package com.bryan.crud.mantenimiento.servicio;

import com.bryan.crud.mantenimiento.dto.MantenimientoDTO;

import java.time.LocalDate;
import java.util.List;

public interface MantenimientoServicio {

    List<MantenimientoDTO> listarTodos();

    List<MantenimientoDTO> listarPorMotor(Integer idMotor);

    List<MantenimientoDTO> listarPorRangoFechas(LocalDate desde, LocalDate hasta);

    MantenimientoDTO obtenerPorId(Integer id);

    MantenimientoDTO crear(MantenimientoDTO dto);

    MantenimientoDTO actualizar(Integer id, MantenimientoDTO dto);

    void eliminar(Integer id);
}