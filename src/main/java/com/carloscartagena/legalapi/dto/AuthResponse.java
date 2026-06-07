package com.carloscartagena.legalapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para respuestas de autenticación.
 * Contiene el token JWT generado tras un login exitoso.
 *
 * @author Carlos Cartagena Álvarez
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    /** Token JWT de acceso */
    private String token;

    /** Tipo de token (Bearer) */
    @Builder.Default
    private String tokenType = "Bearer";

    /** Email del usuario autenticado */
    private String email;

    /** Rol del usuario */
    private String role;

    /** Nombre completo del usuario */
    private String fullName;
}
