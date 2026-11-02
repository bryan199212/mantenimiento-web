package com.bryan.crud.mantenimiento.controlador;

import com.bryan.crud.mantenimiento.dto.AreaDTO;
import com.bryan.crud.mantenimiento.servicio.AreaServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR: Área
 *
 * Endpoints disponibles:
 *   GET    /api/areas           → listar todas
 *   GET    /api/areas/{id}      → obtener una
 *   POST   /api/areas           → crear
 *   PUT    /api/areas/{id}      → actualizar
 *   DELETE /api/areas/{id}      → eliminar
 */
@RestController
@RequestMapping("/api/areas")
@RequiredArgsConstructor
public class AreaControlador {

    private final AreaServicio areaServicio;

    @GetMapping
    public ResponseEntity<List<AreaDTO>> listar() {
        return ResponseEntity.ok(areaServicio.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AreaDTO> obtener(@PathVariable Integer id) {
        return ResponseEntity.ok(areaServicio.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<AreaDTO> crear(@Valid @RequestBody AreaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(areaServicio.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AreaDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody AreaDTO dto) {
        return ResponseEntity.ok(areaServicio.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        areaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}