package com.bryan.crud.mantenimiento.servicio.implementacion;

import com.bryan.crud.mantenimiento.dto.MegadoDTO;
import com.bryan.crud.mantenimiento.entidad.MegadoEntidad;
import com.bryan.crud.mantenimiento.entidad.MotorEntidad;
import com.bryan.crud.mantenimiento.excepcion.RecursoNoEncontradoExcepcion;
import com.bryan.crud.mantenimiento.repositorio.MegadoRepositorio;
import com.bryan.crud.mantenimiento.repositorio.MotorRepositorio;
import com.bryan.crud.mantenimiento.servicio.MegadoServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MegadoServicioImplementacion implements MegadoServicio {

    private final MegadoRepositorio megadoRepositorio;
    private final MotorRepositorio motorRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<MegadoDTO> listarTodos() {
        return megadoRepositorio.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MegadoDTO> listarPorMotor(Integer idMotor) {
        return megadoRepositorio.findByMotor_IdMotorOrderByFechaMegadoDesc(idMotor).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MegadoDTO> listarPorRangoFechas(LocalDate desde, LocalDate hasta) {
        return megadoRepositorio.findByFechaMegadoBetween(desde, hasta).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MegadoDTO obtenerPorId(Integer id) {
        MegadoEntidad megado = megadoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Megado no encontrado con id: " + id));
        return toDTO(megado);
    }

    @Override
    public MegadoDTO crear(MegadoDTO dto) {
        // Validar que el motor exista
        MotorEntidad motor = motorRepositorio.findById(dto.getIdMotor())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));

        MegadoEntidad megado = new MegadoEntidad();
        copiarDatos(dto, megado);
        megado.setMotor(motor);

        return toDTO(megadoRepositorio.save(megado));
    }

    @Override
    public MegadoDTO actualizar(Integer id, MegadoDTO dto) {
        MegadoEntidad megado = megadoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Megado no encontrado con id: " + id));

        MotorEntidad motor = motorRepositorio.findById(dto.getIdMotor())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));

        copiarDatos(dto, megado);
        megado.setMotor(motor);

        return toDTO(megadoRepositorio.save(megado));
    }

    @Override
    public void eliminar(Integer id) {
        MegadoEntidad megado = megadoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Megado no encontrado con id: " + id));
        megadoRepositorio.delete(megado);
    }

    // -------- Mapeo --------
    private void copiarDatos(MegadoDTO dto, MegadoEntidad megado) {
        megado.setFechaMegado(dto.getFechaMegado());
        megado.setVoltajePrueba(dto.getVoltajePrueba());
        megado.setL1TMohm(dto.getL1TMohm());
        megado.setL2TMohm(dto.getL2TMohm());
        megado.setL3TMohm(dto.getL3TMohm());
        megado.setObservaciones(dto.getObservaciones());
    }

    private MegadoDTO toDTO(MegadoEntidad m) {
        return MegadoDTO.builder()
                .idMegado(m.getIdMegado())
                .idMotor(m.getMotor() != null ? m.getMotor().getIdMotor() : null)
                .codigoEquipo(m.getMotor() != null ? m.getMotor().getCodigoEquipo() : null)
                .fechaMegado(m.getFechaMegado())
                .voltajePrueba(m.getVoltajePrueba())
                .l1TMohm(m.getL1TMohm())
                .l2TMohm(m.getL2TMohm())
                .l3TMohm(m.getL3TMohm())
                .observaciones(m.getObservaciones())
                .build();
    }
}
