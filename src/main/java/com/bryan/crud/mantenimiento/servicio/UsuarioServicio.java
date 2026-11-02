package com.bryan.crud.mantenimiento.servicio;

import com.bryan.crud.mantenimiento.dto.RolDTO;
import com.bryan.crud.mantenimiento.dto.UsuarioDTO;

import java.util.List;

public interface UsuarioServicio {

    List<UsuarioDTO> listarTodos();

    UsuarioDTO obtenerPorId(Integer id);

    UsuarioDTO crear(UsuarioDTO dto);

    UsuarioDTO actualizar(Integer id, UsuarioDTO dto);

    void eliminar(Integer id);

    UsuarioDTO cambiarEstado(Integer id, Boolean activo);

    List<RolDTO> listarRoles();
}
