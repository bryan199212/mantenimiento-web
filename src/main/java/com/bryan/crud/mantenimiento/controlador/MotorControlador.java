package com.bryan.crud.mantenimiento.controlador;

import com.bryan.crud.mantenimiento.dto.MotorDTO;
import com.bryan.crud.mantenimiento.servicio.MotorServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/motores")
@RequiredArgsConstructor
public class MotorControlador {

    private final MotorServicio motorServicio;

    @GetMapping
    public ResponseEntity<List<MotorDTO>> listar() {
        return ResponseEntity.ok(motorServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MotorDTO> obtener(@PathVariable Integer id) {
        return ResponseEntity.ok(motorServicio.obtenerPorId(id));
    }

    @GetMapping("/codigo/{codigoEquipo}")
    public ResponseEntity<MotorDTO> obtenerPorCodigo(@PathVariable String codigoEquipo) {
        return ResponseEntity.ok(motorServicio.obtenerPorCodigo(codigoEquipo));
    }

    @GetMapping("/area/{idArea}")
    public ResponseEntity<List<MotorDTO>> listarPorArea(@PathVariable Integer idArea) {
        return ResponseEntity.ok(motorServicio.listarPorArea(idArea));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<MotorDTO>> listarPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(motorServicio.listarPorEstado(estado));
    }

    @PostMapping
    public ResponseEntity<MotorDTO> crear(@Valid @RequestBody MotorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(motorServicio.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MotorDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody MotorDTO dto) {
        return ResponseEntity.ok(motorServicio.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        motorServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
