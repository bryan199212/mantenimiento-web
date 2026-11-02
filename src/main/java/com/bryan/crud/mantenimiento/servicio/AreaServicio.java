package com.bryan.crud.mantenimiento.servicio;

import com.bryan.crud.mantenimiento.dto.AreaDTO;

import java.util.List;

/**
 * SERVICIO (interfaz): Área
 *
 * Define el contrato de operaciones disponibles para las áreas.
 * La implementación real está en implementacion/AreaServicioImplementacion.java
 */
public interface AreaServicio {

    List<AreaDTO> listarTodas();

    AreaDTO obtenerPorId(Integer id);

    AreaDTO crear(AreaDTO dto);

    AreaDTO actualizar(Integer id, AreaDTO dto);

    void eliminar(Integer id);
}
