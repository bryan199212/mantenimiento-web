package com.bryan.crud.mantenimiento.servicio.implementacion;

import com.bryan.crud.mantenimiento.dto.MotorDTO;
import com.bryan.crud.mantenimiento.entidad.AreaEntidad;
import com.bryan.crud.mantenimiento.entidad.MotorEntidad;
import com.bryan.crud.mantenimiento.excepcion.RecursoNoEncontradoExcepcion;
import com.bryan.crud.mantenimiento.repositorio.AreaRepositorio;
import com.bryan.crud.mantenimiento.repositorio.MotorRepositorio;
import com.bryan.crud.mantenimiento.servicio.MotorServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MotorServicioImplementacion implements MotorServicio {

    private final MotorRepositorio motorRepositorio;
    private final AreaRepositorio areaRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<MotorDTO> listarTodos() {
        return motorRepositorio.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MotorDTO> listarPorArea(Integer idArea) {
        return motorRepositorio.findByArea_IdArea(idArea).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MotorDTO> listarPorEstado(String estadoOperativo) {
        return motorRepositorio.findByEstadoOperativo(estadoOperativo).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MotorDTO obtenerPorId(Integer id) {
        MotorEntidad motor = motorRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + id));
        return toDTO(motor);
    }

    @Override
    @Transactional(readOnly = true)
    public MotorDTO obtenerPorCodigo(String codigoEquipo) {
        MotorEntidad motor = motorRepositorio.findByCodigoEquipo(codigoEquipo)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con código: " + codigoEquipo));
        return toDTO(motor);
    }

    @Override
    public MotorDTO crear(MotorDTO dto) {
        // Validar código único
        if (motorRepositorio.existsByCodigoEquipo(dto.getCodigoEquipo())) {
            throw new IllegalArgumentException("Ya existe un motor con el código: " + dto.getCodigoEquipo());
        }

        // Validar que el área exista
        AreaEntidad area = areaRepositorio.findById(dto.getIdArea())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Área no encontrada con id: " + dto.getIdArea()));

        MotorEntidad motor = new MotorEntidad();
        copiarDatos(dto, motor);
        motor.setArea(area);

        return toDTO(motorRepositorio.save(motor));
    }

    @Override
    public MotorDTO actualizar(Integer id, MotorDTO dto) {
        MotorEntidad motor = motorRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + id));

        // Si cambió el código, validar que el nuevo no esté ocupado
        if (!motor.getCodigoEquipo().equals(dto.getCodigoEquipo()) &&
                motorRepositorio.existsByCodigoEquipo(dto.getCodigoEquipo())) {
            throw new IllegalArgumentException("Ya existe otro motor con el código: " + dto.getCodigoEquipo());
        }

        AreaEntidad area = areaRepositorio.findById(dto.getIdArea())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Área no encontrada con id: " + dto.getIdArea()));

        copiarDatos(dto, motor);
        motor.setArea(area);

        return toDTO(motorRepositorio.save(motor));
    }

    @Override
    public void eliminar(Integer id) {
        MotorEntidad motor = motorRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + id));
        motorRepositorio.delete(motor);
    }

    // -------- Mapeo interno --------
    private void copiarDatos(MotorDTO dto, MotorEntidad motor) {
        motor.setCodigoEquipo(dto.getCodigoEquipo());
        motor.setEquipo(dto.getEquipo());
        motor.setMarca(dto.getMarca());
        motor.setModelo(dto.getModelo());
        motor.setPotencia(dto.getPotencia());
        motor.setPotenciaKw(dto.getPotenciaKw());
        motor.setVoltaje(dto.getVoltaje());
        motor.setAmperaje(dto.getAmperaje());
        motor.setRpm(dto.getRpm());
        motor.setFrecuenciaHz(dto.getFrecuenciaHz());
        motor.setTieneVfd(dto.getTieneVfd());
        motor.setFabricanteVfd(dto.getFabricanteVfd());
        motor.setModeloVfd(dto.getModeloVfd());
        motor.setTipoArranque(dto.getTipoArranque());
        motor.setEstadoOperativo(dto.getEstadoOperativo());
        motor.setObservaciones(dto.getObservaciones());
    }

    private MotorDTO toDTO(MotorEntidad m) {
        return MotorDTO.builder()
                .idMotor(m.getIdMotor())
                .idArea(m.getArea() != null ? m.getArea().getIdArea() : null)
                .nombreArea(m.getArea() != null ? m.getArea().getNombreArea() : null)
                .codigoEquipo(m.getCodigoEquipo())
                .equipo(m.getEquipo())
                .marca(m.getMarca())
                .modelo(m.getModelo())
                .potencia(m.getPotencia())
                .potenciaKw(m.getPotenciaKw())
                .voltaje(m.getVoltaje())
                .amperaje(m.getAmperaje())
                .rpm(m.getRpm())
                .frecuenciaHz(m.getFrecuenciaHz())
                .tieneVfd(m.getTieneVfd())
                .fabricanteVfd(m.getFabricanteVfd())
                .modeloVfd(m.getModeloVfd())
                .tipoArranque(m.getTipoArranque())
                .estadoOperativo(m.getEstadoOperativo())
                .observaciones(m.getObservaciones())
                .build();
    }
}
