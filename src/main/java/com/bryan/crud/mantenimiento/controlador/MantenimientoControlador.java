package com.bryan.crud.mantenimiento.controlador;

import com.bryan.crud.mantenimiento.dto.MantenimientoDTO;
import com.bryan.crud.mantenimiento.servicio.MantenimientoServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/mantenimientos")
@RequiredArgsConstructor
public class MantenimientoControlador {

    private final MantenimientoServicio mantenimientoServicio;

    @GetMapping
    public ResponseEntity<List<MantenimientoDTO>> listar() {
        return ResponseEntity.ok(mantenimientoServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MantenimientoDTO> obtener(@PathVariable Integer id) {
        return ResponseEntity.ok(mantenimientoServicio.obtenerPorId(id));
    }

    @GetMapping("/motor/{idMotor}")
    public ResponseEntity<List<MantenimientoDTO>> listarPorMotor(@PathVariable Integer idMotor) {
        return ResponseEntity.ok(mantenimientoServicio.listarPorMotor(idMotor));
    }

    @GetMapping("/rango")
    public ResponseEntity<List<MantenimientoDTO>> listarPorRango(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return ResponseEntity.ok(mantenimientoServicio.listarPorRangoFechas(desde, hasta));
    }

    @PostMapping
    public ResponseEntity<MantenimientoDTO> crear(@Valid @RequestBody MantenimientoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mantenimientoServicio.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MantenimientoDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody MantenimientoDTO dto) {
        return ResponseEntity.ok(mantenimientoServicio.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        mantenimientoServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
