package com.bryan.crud.mantenimiento.servicio.implementacion;

import com.bryan.crud.mantenimiento.dto.VariadorDTO;
import com.bryan.crud.mantenimiento.entidad.MotorEntidad;
import com.bryan.crud.mantenimiento.entidad.VariadorEntidad;
import com.bryan.crud.mantenimiento.excepcion.RecursoNoEncontradoExcepcion;
import com.bryan.crud.mantenimiento.repositorio.MotorRepositorio;
import com.bryan.crud.mantenimiento.repositorio.VariadorRepositorio;
import com.bryan.crud.mantenimiento.servicio.VariadorServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VariadorServicioImplementacion implements VariadorServicio {

    private final VariadorRepositorio variadorRepositorio;
    private final MotorRepositorio motorRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<VariadorDTO> listarTodos() {
        return variadorRepositorio.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VariadorDTO> listarPorMotor(Integer idMotor) {
        return variadorRepositorio.findByMotor_IdMotor(idMotor).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VariadorDTO obtenerPorId(Integer id) {
        VariadorEntidad v = variadorRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Variador no encontrado con id: " + id));
        return toDTO(v);
    }

    @Override
    public VariadorDTO crear(VariadorDTO dto) {
        MotorEntidad motor = null;
        // El motor es OPCIONAL en variadores
        if (dto.getIdMotor() != null) {
            motor = motorRepositorio.findById(dto.getIdMotor())
                    .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));
        }

        VariadorEntidad v = new VariadorEntidad();
        copiarDatos(dto, v);
        v.setMotor(motor);

        return toDTO(variadorRepositorio.save(v));
    }

    @Override
    public VariadorDTO actualizar(Integer id, VariadorDTO dto) {
        VariadorEntidad v = variadorRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Variador no encontrado con id: " + id));

        MotorEntidad motor = null;
        if (dto.getIdMotor() != null) {
            motor = motorRepositorio.findById(dto.getIdMotor())
                    .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));
        }

        copiarDatos(dto, v);
        v.setMotor(motor);

        return toDTO(variadorRepositorio.save(v));
    }

    @Override
    public void eliminar(Integer id) {
        VariadorEntidad v = variadorRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Variador no encontrado con id: " + id));
        variadorRepositorio.delete(v);
    }

    private void copiarDatos(VariadorDTO dto, VariadorEntidad v) {
        v.setFabricante(dto.getFabricante());
        v.setModelo(dto.getModelo());
        v.setPotenciaHp(dto.getPotenciaHp());
        v.setVoltajeEntrada(dto.getVoltajeEntrada());
        v.setVoltajeSalida(dto.getVoltajeSalida());
        v.setObservaciones(dto.getObservaciones());
    }

    private VariadorDTO toDTO(VariadorEntidad v) {
        return VariadorDTO.builder()
                .idVfd(v.getIdVfd())
                .idMotor(v.getMotor() != null ? v.getMotor().getIdMotor() : null)
                .codigoEquipo(v.getMotor() != null ? v.getMotor().getCodigoEquipo() : null)
                .fabricante(v.getFabricante())
                .modelo(v.getModelo())
                .potenciaHp(v.getPotenciaHp())
                .voltajeEntrada(v.getVoltajeEntrada())
                .voltajeSalida(v.getVoltajeSalida())
                .observaciones(v.getObservaciones())
                .build();
    }
}