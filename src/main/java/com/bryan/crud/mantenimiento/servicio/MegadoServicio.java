package com.bryan.crud.mantenimiento.servicio;

import com.bryan.crud.mantenimiento.dto.MegadoDTO;

import java.time.LocalDate;
import java.util.List;

/**
 * SERVICIO: Megado
 *
 * Operaciones disponibles para gestionar los megados (pruebas de aislamiento).
 */
public interface MegadoServicio {

    List<MegadoDTO> listarTodos();

    List<MegadoDTO> listarPorMotor(Integer idMotor);

    List<MegadoDTO> listarPorRangoFechas(LocalDate desde, LocalDate hasta);

    MegadoDTO obtenerPorId(Integer id);

    MegadoDTO crear(MegadoDTO dto);

    MegadoDTO actualizar(Integer id, MegadoDTO dto);

    void eliminar(Integer id);
}
