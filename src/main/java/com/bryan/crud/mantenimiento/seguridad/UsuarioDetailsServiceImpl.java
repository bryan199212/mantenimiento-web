package com.bryan.crud.mantenimiento.seguridad;

import com.bryan.crud.mantenimiento.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * SERVICIO: Carga de usuarios para Spring Security
 *
 * Cuando el usuario intenta hacer login, Spring Security llama a
 * loadUserByUsername() para obtener los datos del usuario desde la BD.
 *
 * Si el usuario no existe, se lanza UsernameNotFoundException.
 */
@Service
@RequiredArgsConstructor
public class UsuarioDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepositorio usuarioRepositorio;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return usuarioRepositorio.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
    }
}
