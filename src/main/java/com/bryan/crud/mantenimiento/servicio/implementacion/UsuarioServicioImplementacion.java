package com.bryan.crud.mantenimiento.servicio.implementacion;

import com.bryan.crud.mantenimiento.dto.RolDTO;
import com.bryan.crud.mantenimiento.dto.UsuarioDTO;
import com.bryan.crud.mantenimiento.entidad.RolEntidad;
import com.bryan.crud.mantenimiento.entidad.UsuarioEntidad;
import com.bryan.crud.mantenimiento.excepcion.RecursoNoEncontradoExcepcion;
import com.bryan.crud.mantenimiento.repositorio.RolRepositorio;
import com.bryan.crud.mantenimiento.repositorio.UsuarioRepositorio;
import com.bryan.crud.mantenimiento.servicio.UsuarioServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioServicioImplementacion implements UsuarioServicio {

    private final UsuarioRepositorio usuarioRepositorio;
    private final RolRepositorio rolRepositorio;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioDTO> listarTodos() {
        return usuarioRepositorio.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDTO obtenerPorId(Integer id) {
        UsuarioEntidad u = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado con id: " + id));
        return toDTO(u);
    }

    @Override
    public UsuarioDTO crear(UsuarioDTO dto) {
        if (usuarioRepositorio.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Ya existe un usuario con el username: " + dto.getUsername());
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria al crear un usuario");
        }

        RolEntidad rol = rolRepositorio.findById(dto.getIdRol())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Rol no encontrado con id: " + dto.getIdRol()));

        UsuarioEntidad u = new UsuarioEntidad();
        u.setNombreCompleto(dto.getNombreCompleto());
        u.setUsername(dto.getUsername());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setRol(rol);
        u.setActivo(dto.getActivo() != null ? dto.getActivo() : true);

        return toDTO(usuarioRepositorio.save(u));
    }

    @Override
    public UsuarioDTO actualizar(Integer id, UsuarioDTO dto) {
        UsuarioEntidad u = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado con id: " + id));

        // Validar username único si cambió
        if (!u.getUsername().equals(dto.getUsername()) &&
                usuarioRepositorio.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Ya existe otro usuario con el username: " + dto.getUsername());
        }

        RolEntidad rol = rolRepositorio.findById(dto.getIdRol())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Rol no encontrado con id: " + dto.getIdRol()));

        u.setNombreCompleto(dto.getNombreCompleto());
        u.setUsername(dto.getUsername());
        u.setRol(rol);
        if (dto.getActivo() != null) {
            u.setActivo(dto.getActivo());
        }
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            u.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        return toDTO(usuarioRepositorio.save(u));
    }

    @Override
    public void eliminar(Integer id) {
        UsuarioEntidad u = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado con id: " + id));
        usuarioRepositorio.delete(u);
    }

    @Override
    public UsuarioDTO cambiarEstado(Integer id, Boolean activo) {
        UsuarioEntidad u = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado con id: " + id));
        u.setActivo(activo);
        return toDTO(usuarioRepositorio.save(u));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolDTO> listarRoles() {
        return rolRepositorio.findAll().stream()
                .map(r -> RolDTO.builder()
                        .idRol(r.getIdRol())
                        .nombre(r.getNombre())
                        .build())
                .toList();
    }

    // -------- Mapeo --------
    private UsuarioDTO toDTO(UsuarioEntidad u) {
        return UsuarioDTO.builder()
                .idUsuario(u.getIdUsuario())
                .nombreCompleto(u.getNombreCompleto())
                .username(u.getUsername())
                .idRol(u.getRol() != null ? u.getRol().getIdRol() : null)
                .nombreRol(u.getRol() != null ? u.getRol().getNombre() : null)
                .activo(u.getActivo())
                .build();
    }
}
