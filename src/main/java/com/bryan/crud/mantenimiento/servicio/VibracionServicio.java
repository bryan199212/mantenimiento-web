package com.bryan.crud.mantenimiento.servicio;

import com.bryan.crud.mantenimiento.dto.VibracionDTO;

import java.time.LocalDate;
import java.util.List;

public interface VibracionServicio {

    List<VibracionDTO> listarTodos();

    List<VibracionDTO> listarPorMotor(Integer idMotor);

    List<VibracionDTO> listarPorRangoFechas(LocalDate desde, LocalDate hasta);

    VibracionDTO obtenerPorId(Integer id);

    VibracionDTO crear(VibracionDTO dto);

    VibracionDTO actualizar(Integer id, VibracionDTO dto);

    void eliminar(Integer id);
}
