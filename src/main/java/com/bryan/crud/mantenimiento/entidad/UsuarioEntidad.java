package com.bryan.crud.mantenimiento.entidad;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * ENTIDAD: Usuario
 *
 * Representa un usuario del sistema.
 * Implementa UserDetails para que Spring Security pueda autenticarlo.
 */
@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEntidad implements  UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    @Column(name = "nombre_completo", nullable = false, length = 150)
    private String nombreCompleto;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_rol", nullable = false,
            foreignKey = @ForeignKey(name = "usuarios_id_rol_fkey"))
    private RolEntidad rol;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    // ============================================
    // MÉTODOS REQUERIDOS POR UserDetails
    // Spring Security los usa para autenticar
    // ============================================

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Convertimos el rol (ADMINISTRADOR) en un "Authority" que Spring entiende
        return List.of(new SimpleGrantedAuthority(rol.getNombre()));
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return activo != null && activo; }

}
