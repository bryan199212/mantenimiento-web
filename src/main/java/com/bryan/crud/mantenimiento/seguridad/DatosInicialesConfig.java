package com.bryan.crud.mantenimiento.seguridad;

import com.bryan.crud.mantenimiento.entidad.RolEntidad;
import com.bryan.crud.mantenimiento.entidad.UsuarioEntidad;
import com.bryan.crud.mantenimiento.repositorio.RolRepositorio;
import com.bryan.crud.mantenimiento.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * DATOS INICIALES
 *
 * Se ejecuta UNA VEZ al arrancar la aplicación.
 *
 * Crea automáticamente:
 *   - Los 4 roles: ADMINISTRADOR, SUPERVISOR, PLANER, TECNICO
 *   - 4 usuarios de prueba con contraseña 123456
 *
 * Si ya existen, no los duplica.
 */
@Component
@RequiredArgsConstructor
public class DatosInicialesConfig implements CommandLineRunner {

    private final UsuarioRepositorio usuarioRepositorio;
    private final RolRepositorio rolRepositorio;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        System.out.println("=================================================");
        System.out.println("  INICIANDO CARGA DE DATOS INICIALES");
        System.out.println("=================================================");

        // 1. Crear roles si no existen
        crearRolSiNoExiste("ADMINISTRADOR");
        crearRolSiNoExiste("SUPERVISOR");
        crearRolSiNoExiste("PLANER");
        crearRolSiNoExiste("TECNICO");

        // 2. Crear usuarios de prueba
        crearUsuarioSiNoExiste("Bryan Admin", "admin", "123456", "ADMINISTRADOR");
        crearUsuarioSiNoExiste("Juan Supervisor", "supervisor", "123456", "SUPERVISOR");
        crearUsuarioSiNoExiste("Maria Planer", "planer", "123456", "PLANER");
        crearUsuarioSiNoExiste("Pedro Tecnico", "tecnico", "123456", "TECNICO");

        System.out.println("=================================================");
        System.out.println("  CARGA DE DATOS COMPLETADA");
        System.out.println("=================================================");
    }

    private void crearRolSiNoExiste(String nombre) {
        if (rolRepositorio.findByNombre(nombre).isEmpty()) {
            RolEntidad rol = new RolEntidad();
            rol.setNombre(nombre);
            rolRepositorio.save(rol);
            System.out.println("✅ Rol creado: " + nombre);
        } else {
            System.out.println("ℹ️  Rol ya existe: " + nombre);
        }
    }

    private void crearUsuarioSiNoExiste(String nombreCompleto, String username, String password, String rolNombre) {
        if (usuarioRepositorio.findByUsername(username).isEmpty()) {
            RolEntidad rol = rolRepositorio.findByNombre(rolNombre)
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + rolNombre));

            UsuarioEntidad usuario = new UsuarioEntidad();
            usuario.setNombreCompleto(nombreCompleto);
            usuario.setUsername(username);
            usuario.setPassword(passwordEncoder.encode(password));
            usuario.setRol(rol);
            usuario.setActivo(true);
            usuarioRepositorio.save(usuario);
            System.out.println("✅ Usuario creado: " + username + " / " + password + " (rol: " + rolNombre + ")");
        } else {
            System.out.println("ℹ️  Usuario ya existe: " + username);
        }
    }
}