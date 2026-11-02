package com.bryan.crud.mantenimiento.servicio.implementacion;

import com.bryan.crud.mantenimiento.dto.AreaDTO;
import com.bryan.crud.mantenimiento.entidad.AreaEntidad;
import com.bryan.crud.mantenimiento.excepcion.RecursoNoEncontradoExcepcion;
import com.bryan.crud.mantenimiento.repositorio.AreaRepositorio;
import com.bryan.crud.mantenimiento.servicio.AreaServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * IMPLEMENTACIÓN: Área
 *
 * @Service → Spring lo detecta y lo registra como bean.
 * @RequiredArgsConstructor → Lombok inyecta los repositorios por constructor.
 * @Transactional → todos los métodos se ejecutan en una transacción.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class AreaServicioImplementacion implements AreaServicio {

    private final AreaRepositorio areaRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<AreaDTO> listarTodas() {
        return areaRepositorio.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AreaDTO obtenerPorId(Integer id) {
        AreaEntidad area = areaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Área no encontrada con id: " + id));
        return toDTO(area);
    }

    @Override
    public AreaDTO crear(AreaDTO dto) {
        // Validar que no exista el nombre
        if (areaRepositorio.existsByNombreArea(dto.getNombreArea())) {
            throw new IllegalArgumentException("Ya existe un área con el nombre: " + dto.getNombreArea());
        }

        AreaEntidad area = new AreaEntidad();
        area.setNombreArea(dto.getNombreArea());

        return toDTO(areaRepositorio.save(area));
    }

    @Override
    public AreaDTO actualizar(Integer id, AreaDTO dto) {
        AreaEntidad area = areaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Área no encontrada con id: " + id));

        // Si cambió el nombre, validar que el nuevo no esté ocupado por otra área
        if (!area.getNombreArea().equals(dto.getNombreArea()) &&
                areaRepositorio.existsByNombreArea(dto.getNombreArea())) {
            throw new IllegalArgumentException("Ya existe otra área con el nombre: " + dto.getNombreArea());
        }

        area.setNombreArea(dto.getNombreArea());
        return toDTO(areaRepositorio.save(area));
    }

    @Override
    public void eliminar(Integer id) {
        AreaEntidad area = areaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Área no encontrada con id: " + id));

        areaRepositorio.delete(area);
    }

    // ============================================
    // MAPEO: Entidad ↔ DTO
    // ============================================
    private AreaDTO toDTO(AreaEntidad a) {
        return AreaDTO.builder()
                .idArea(a.getIdArea())
                .nombreArea(a.getNombreArea())
                .build();
    }
}