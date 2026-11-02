package com.bryan.crud.mantenimiento.servicio.implementacion;

import com.bryan.crud.mantenimiento.dto.MantenimientoDTO;
import com.bryan.crud.mantenimiento.entidad.MantenimientoEntidad;
import com.bryan.crud.mantenimiento.entidad.MotorEntidad;
import com.bryan.crud.mantenimiento.excepcion.RecursoNoEncontradoExcepcion;
import com.bryan.crud.mantenimiento.repositorio.MantenimientoRepositorio;
import com.bryan.crud.mantenimiento.repositorio.MotorRepositorio;
import com.bryan.crud.mantenimiento.servicio.MantenimientoServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MantenimientoServicioImplementacion implements MantenimientoServicio {

    private final MantenimientoRepositorio mantenimientoRepositorio;
    private final MotorRepositorio motorRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<MantenimientoDTO> listarTodos() {
        return mantenimientoRepositorio.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MantenimientoDTO> listarPorMotor(Integer idMotor) {
        // 👇 Cambiado de FechaMantenimiento a FechaReporte
        return mantenimientoRepositorio.findByMotor_IdMotorOrderByFechaReporteDesc(idMotor).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MantenimientoDTO> listarPorRangoFechas(LocalDate desde, LocalDate hasta) {
        // 👇 Cambiado de FechaMantenimiento a FechaReporte
        return mantenimientoRepositorio.findByFechaReporteBetween(desde, hasta).stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MantenimientoDTO obtenerPorId(Integer id) {
        MantenimientoEntidad m = mantenimientoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Mantenimiento no encontrado con id: " + id));
        return toDTO(m);
    }

    @Override
    public MantenimientoDTO crear(MantenimientoDTO dto) {
        MotorEntidad motor = motorRepositorio.findById(dto.getIdMotor())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));

        MantenimientoEntidad m = new MantenimientoEntidad();
        copiarDatos(dto, m);
        m.setMotor(motor);

        return toDTO(mantenimientoRepositorio.save(m));
    }

    @Override
    public MantenimientoDTO actualizar(Integer id, MantenimientoDTO dto) {
        MantenimientoEntidad m = mantenimientoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Mantenimiento no encontrado con id: " + id));

        MotorEntidad motor = motorRepositorio.findById(dto.getIdMotor())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Motor no encontrado con id: " + dto.getIdMotor()));

        copiarDatos(dto, m);
        m.setMotor(motor);

        return toDTO(mantenimientoRepositorio.save(m));
    }

    @Override
    public void eliminar(Integer id) {
        MantenimientoEntidad m = mantenimientoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Mantenimiento no encontrado con id: " + id));
        mantenimientoRepositorio.delete(m);
    }

    // ==========================================
    // MAPEO DE DATOS (DTO -> Entidad)
    // ==========================================
    private void copiarDatos(MantenimientoDTO dto, MantenimientoEntidad m) {
        m.setNumeroOt(dto.getNumeroOt());
        m.setFechaReporte(dto.getFechaReporte());
        m.setTipoMantenimiento(dto.getTipoMantenimiento());
        m.setTipoActividad(dto.getTipoActividad());
        m.setSistema(dto.getSistema());
        m.setTareaMantenimiento(dto.getTareaMantenimiento());
        m.setFechaPlanificada(dto.getFechaPlanificada());
        m.setHorasMantenimiento(dto.getHorasMantenimiento());
        m.setEstadoOt(dto.getEstadoOt());
        m.setFechaInicialReal(dto.getFechaInicialReal());
        m.setFechaFinalReal(dto.getFechaFinalReal());
        m.setHorasReales(dto.getHorasReales());
        m.setHorometro(dto.getHorometro());
        m.setRequiereParada(dto.getRequiereParada());
        m.setTecnicoLider(dto.getTecnicoLider());
        m.setHrMto24(dto.getHrMto24());
        m.setOperaciones(dto.getOperaciones());
        m.setMateriales(dto.getMateriales());
        m.setPersonal(dto.getPersonal());
        m.setBacklogObservaciones(dto.getBacklogObservaciones());
    }

    // ==========================================
    // MAPEO DE DATOS (Entidad -> DTO)
    // ==========================================
    private MantenimientoDTO toDTO(MantenimientoEntidad m) {
        return MantenimientoDTO.builder()
                .idMantenimiento(m.getIdMantenimiento())
                .idMotor(m.getMotor() != null ? m.getMotor().getIdMotor() : null)
                .codigoEquipo(m.getMotor() != null ? m.getMotor().getCodigoEquipo() : null)
                .numeroOt(m.getNumeroOt())
                .fechaReporte(m.getFechaReporte())
                .tipoMantenimiento(m.getTipoMantenimiento())
                .tipoActividad(m.getTipoActividad())
                .sistema(m.getSistema())
                .tareaMantenimiento(m.getTareaMantenimiento())
                .fechaPlanificada(m.getFechaPlanificada())
                .horasMantenimiento(m.getHorasMantenimiento())
                .estadoOt(m.getEstadoOt())
                .fechaInicialReal(m.getFechaInicialReal())
                .fechaFinalReal(m.getFechaFinalReal())
                .horasReales(m.getHorasReales())
                .horometro(m.getHorometro())
                .requiereParada(m.getRequiereParada())
                .tecnicoLider(m.getTecnicoLider())
                .hrMto24(m.getHrMto24())
                .operaciones(m.getOperaciones())
                .materiales(m.getMateriales())
                .personal(m.getPersonal())
                .backlogObservaciones(m.getBacklogObservaciones())
                .build();
    }
}

