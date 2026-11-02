package com.bryan.crud.mantenimiento.servicio.implementacion;

import com.bryan.crud.mantenimiento.dto.VibracionDTO;
import com.bryan.crud.mantenimiento.entidad.MotorEntidad;
import com.bryan.crud.mantenimiento.entidad.VibracionEntidad;
import com.bryan.crud.mantenimiento.excepcion.RecursoNoEncontradoExcepcion;
import com.bryan.crud.mantenimiento.repositorio.MotorRepositorio;
import com.bryan.crud.mantenimiento.repositorio.VibracionRepositorio;
import com.bryan.crud.mantenimiento.servicio.VibracionServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VibracionServicioImplementacion implements VibracionServicio {

    private final VibracionRepositorio vibracionRepositorio;
    private final MotorRepositorio motorRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<VibracionDTO> listarTodos() {
        return vibracionRepositorio.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VibracionDTO> listarPorMotor(Integer idMotor) {
        return vibracionRepositorio.findByMotor_IdMotorOrderByFechaMedicionDesc(idMotor).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VibracionDTO> listarPorRangoFechas(LocalDate desde, LocalDate hasta) {
        return vibracionRepositorio.findByFechaMedicionBetween(desde, hasta).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VibracionDTO obtenerPorId(Integer id) {
        VibracionEntidad v = vibracionRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Vibración no encontrada con id: " + id));
        return toDTO(v);
    }

    @Override
    public VibracionDTO crear(VibracionDTO dto) {
        MotorEntidad motor = motorRepositorio.findById(dto.getIdMotor())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));

        VibracionEntidad vibracion = new VibracionEntidad();
        copiarDatos(dto, vibracion);
        vibracion.setMotor(motor);

        return toDTO(vibracionRepositorio.save(vibracion));
    }

    @Override
    public VibracionDTO actualizar(Integer id, VibracionDTO dto) {
        VibracionEntidad vibracion = vibracionRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Vibración no encontrada con id: " + id));

        MotorEntidad motor = motorRepositorio.findById(dto.getIdMotor())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));

        copiarDatos(dto, vibracion);
        vibracion.setMotor(motor);

        return toDTO(vibracionRepositorio.save(vibracion));
    }

    @Override
    public void eliminar(Integer id) {
        VibracionEntidad v = vibracionRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Vibración no encontrada con id: " + id));
        vibracionRepositorio.delete(v);
    }

    private void copiarDatos(VibracionDTO dto, VibracionEntidad v) {
        v.setFechaMedicion(dto.getFechaMedicion());
        v.setRpm(dto.getRpm());
        v.setLlHorizontal(dto.getLlHorizontal());
        v.setLlVertical(dto.getLlVertical());
        v.setLlAxial(dto.getLlAxial());
        v.setLaHorizontal(dto.getLaHorizontal());
        v.setLaVertical(dto.getLaVertical());
        v.setLaAxial(dto.getLaAxial());
        v.setTemperaturaMotor(dto.getTemperaturaMotor());
        v.setObservaciones(dto.getObservaciones());
    }

    private VibracionDTO toDTO(VibracionEntidad v) {
        return VibracionDTO.builder()
                .idVibracion(v.getIdVibracion())
                .idMotor(v.getMotor() != null ? v.getMotor().getIdMotor() : null)
                .codigoEquipo(v.getMotor() != null ? v.getMotor().getCodigoEquipo() : null)
                .fechaMedicion(v.getFechaMedicion())
                .rpm(v.getRpm())
                .llHorizontal(v.getLlHorizontal())
                .llVertical(v.getLlVertical())
                .llAxial(v.getLlAxial())
                .laHorizontal(v.getLaHorizontal())
                .laVertical(v.getLaVertical())
                .laAxial(v.getLaAxial())
                .temperaturaMotor(v.getTemperaturaMotor())
                .observaciones(v.getObservaciones())
                .build();
    }
}

