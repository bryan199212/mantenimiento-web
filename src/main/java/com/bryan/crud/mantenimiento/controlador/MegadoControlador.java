package com.bryan.crud.mantenimiento.controlador;

import com.bryan.crud.mantenimiento.dto.MegadoDTO;
import com.bryan.crud.mantenimiento.servicio.MegadoServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/megados")
@RequiredArgsConstructor
public class MegadoControlador {

    private final MegadoServicio megadoServicio;

    @GetMapping
    public ResponseEntity<List<MegadoDTO>> listar() {
        return ResponseEntity.ok(megadoServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MegadoDTO> obtener(@PathVariable Integer id) {
        return ResponseEntity.ok(megadoServicio.obtenerPorId(id));
    }

    @GetMapping("/motor/{idMotor}")
    public ResponseEntity<List<MegadoDTO>> listarPorMotor(@PathVariable Integer idMotor) {
        return ResponseEntity.ok(megadoServicio.listarPorMotor(idMotor));
    }

    @GetMapping("/rango")
    public ResponseEntity<List<MegadoDTO>> listarPorRango(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return ResponseEntity.ok(megadoServicio.listarPorRangoFechas(desde, hasta));
    }

    @PostMapping
    public ResponseEntity<MegadoDTO> crear(@Valid @RequestBody MegadoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(megadoServicio.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MegadoDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody MegadoDTO dto) {
        return ResponseEntity.ok(megadoServicio.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        megadoServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}