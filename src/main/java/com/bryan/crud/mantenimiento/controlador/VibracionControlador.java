package com.bryan.crud.mantenimiento.controlador;

import com.bryan.crud.mantenimiento.dto.VibracionDTO;
import com.bryan.crud.mantenimiento.servicio.VibracionServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/vibraciones")
@RequiredArgsConstructor
public class VibracionControlador {

    private final VibracionServicio vibracionServicio;

    @GetMapping
    public ResponseEntity<List<VibracionDTO>> listar() {
        return ResponseEntity.ok(vibracionServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VibracionDTO> obtener(@PathVariable Integer id) {
        return ResponseEntity.ok(vibracionServicio.obtenerPorId(id));
    }

    @GetMapping("/motor/{idMotor}")
    public ResponseEntity<List<VibracionDTO>> listarPorMotor(@PathVariable Integer idMotor) {
        return ResponseEntity.ok(vibracionServicio.listarPorMotor(idMotor));
    }

    @GetMapping("/rango")
    public ResponseEntity<List<VibracionDTO>> listarPorRango(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return ResponseEntity.ok(vibracionServicio.listarPorRangoFechas(desde, hasta));
    }

    @PostMapping
    public ResponseEntity<VibracionDTO> crear(@Valid @RequestBody VibracionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vibracionServicio.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VibracionDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody VibracionDTO dto) {
        return ResponseEntity.ok(vibracionServicio.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        vibracionServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
