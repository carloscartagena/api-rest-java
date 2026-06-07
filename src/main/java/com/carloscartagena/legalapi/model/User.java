package com.carloscartagena.legalapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * Entidad Usuario del sistema legal.
 * Implementa UserDetails de Spring Security para la autenticación JWT.
 * Soporta tres roles: ADMIN, LAWYER (Abogado) y USER (Cliente).
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class User implements UserDetails {

    /**
     * Enumeración de roles del sistema.
     * ADMIN: Administrador del sistema con acceso total.
     * LAWYER: Abogado con acceso a gestión de documentos y contratos.
     * USER: Cliente con acceso limitado a sus propios documentos.
     */
    public enum Role {
        ADMIN,
        LAWYER,
        USER
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String firstName;

    @Column(name = "apellido", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "contrasena", nullable = false)
    private String password;

    @Column(name = "telefono")
    private String phone;

    @Column(name = "direccion")
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false)
    private Role role;

    @Column(name = "activo")
    @Builder.Default
    private Boolean active = true;

    @Column(name = "fecha_creacion")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "fecha_actualizacion")
    private LocalDateTime updatedAt;

    // ==========================================
    // Implementación de UserDetails
    // ==========================================

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return active;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return active;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
