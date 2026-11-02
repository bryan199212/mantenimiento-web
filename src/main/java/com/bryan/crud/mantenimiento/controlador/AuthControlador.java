package com.bryan.crud.mantenimiento.controlador;

import com.bryan.crud.mantenimiento.dto.AuthRequestDTO;
import com.bryan.crud.mantenimiento.dto.AuthResponseDTO;
import com.bryan.crud.mantenimiento.entidad.UsuarioEntidad;
import com.bryan.crud.mantenimiento.seguridad.JwtServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

/**
 * CONTROLADOR: Autenticación
 *
 * Endpoint público (no requiere token):
 *   POST /api/auth/login
 *   Body: { "username": "admin", "password": "123456" }
 *   Respuesta: { "token": "eyJhbG...", "username": "admin", "rol": "ADMINISTRADOR" }
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthControlador {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtServicio jwtServicio;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthRequestDTO request) {

        // 1. Autenticar las credenciales contra la BD
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 2. Cargar el usuario completo
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());

        // 3. Generar el token JWT
        String jwt = jwtServicio.generarToken(userDetails);

        // 4. Devolver respuesta con el token + datos del usuario
        UsuarioEntidad usuario = (UsuarioEntidad) userDetails;
        return ResponseEntity.ok(AuthResponseDTO.builder()
                .token(jwt)
                .username(usuario.getUsername())
                .nombreCompleto(usuario.getNombreCompleto())
                .rol(usuario.getRol().getNombre())
                .build());
    }
}

