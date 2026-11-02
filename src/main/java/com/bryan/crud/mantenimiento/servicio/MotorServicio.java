package com.bryan.crud.mantenimiento.servicio;

import com.bryan.crud.mantenimiento.dto.MotorDTO;

import java.util.List;

public interface MotorServicio {

    List<MotorDTO> listarTodos();

    List<MotorDTO> listarPorArea(Integer idArea);

    List<MotorDTO> listarPorEstado(String estadoOperativo);

    MotorDTO obtenerPorId(Integer id);

    MotorDTO obtenerPorCodigo(String codigoEquipo);

    MotorDTO crear(MotorDTO dto);

    MotorDTO actualizar(Integer id, MotorDTO dto);

    void eliminar(Integer id);
}