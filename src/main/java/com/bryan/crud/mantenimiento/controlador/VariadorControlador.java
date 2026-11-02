package com.bryan.crud.mantenimiento.controlador;

import com.bryan.crud.mantenimiento.dto.VariadorDTO;
import com.bryan.crud.mantenimiento.servicio.VariadorServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/variadores")
@RequiredArgsConstructor
public class VariadorControlador {

    private final VariadorServicio variadorServicio;

    @GetMapping
    public ResponseEntity<List<VariadorDTO>> listar() {
        return ResponseEntity.ok(variadorServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VariadorDTO> obtener(@PathVariable Integer id) {
        return ResponseEntity.ok(variadorServicio.obtenerPorId(id));
    }

    @GetMapping("/motor/{idMotor}")
    public ResponseEntity<List<VariadorDTO>> listarPorMotor(@PathVariable Integer idMotor) {
        return ResponseEntity.ok(variadorServicio.listarPorMotor(idMotor));
    }

    @PostMapping
    public ResponseEntity<VariadorDTO> crear(@Valid @RequestBody VariadorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(variadorServicio.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VariadorDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody VariadorDTO dto) {
        return ResponseEntity.ok(variadorServicio.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        variadorServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}