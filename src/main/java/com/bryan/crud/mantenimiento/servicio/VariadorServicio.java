package com.bryan.crud.mantenimiento.servicio;

import com.bryan.crud.mantenimiento.dto.VariadorDTO;

import java.util.List;

public interface VariadorServicio {

    List<VariadorDTO> listarTodos();

    List<VariadorDTO> listarPorMotor(Integer idMotor);

    VariadorDTO obtenerPorId(Integer id);

    VariadorDTO crear(VariadorDTO dto);

    VariadorDTO actualizar(Integer id, VariadorDTO dto);

    void eliminar(Integer id);
}

