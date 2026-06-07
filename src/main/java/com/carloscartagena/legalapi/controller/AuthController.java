package com.carloscartagena.legalapi.controller;

import com.carloscartagena.legalapi.dto.ApiResponse;
import com.carloscartagena.legalapi.dto.AuthRequest;
import com.carloscartagena.legalapi.dto.AuthResponse;
import com.carloscartagena.legalapi.dto.RegisterRequest;
import com.carloscartagena.legalapi.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para operaciones de autenticación.
 * Maneja el registro de usuarios y el inicio de sesión (login).
 * Endpoints públicos (no requieren autenticación JWT).
 *
 * @author Carlos Cartagena Álvarez
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Endpoints de registro y login de usuarios")
public class AuthController {

    private final AuthService authService;

    /**
     * Registra un nuevo usuario en el sistema.
     * POST /api/auth/register
     *
     * @param request datos de registro
     * @return token JWT y datos del usuario creado
     */
    @PostMapping("/register")
    @Operation(
            summary = "Registrar nuevo usuario",
            description = "Crea una nueva cuenta de usuario y retorna el token JWT de acceso"
    )
    public ResponseEntity<ApiResponse<AuthResponse>> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        AuthResponse authResponse = authService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Usuario registrado exitosamente", authResponse));
    }

    /**
     * Autentica un usuario existente.
     * POST /api/auth/login
     *
     * @param request credenciales (email y contraseña)
     * @return token JWT y datos del usuario
     */
    @PostMapping("/login")
    @Operation(
            summary = "Iniciar sesión",
            description = "Autentica al usuario con email y contraseña, retorna token JWT"
    )
    public ResponseEntity<ApiResponse<AuthResponse>> authenticate(
            @Valid @RequestBody AuthRequest request
    ) {
        AuthResponse authResponse = authService.authenticate(request);
        return ResponseEntity
                .ok(ApiResponse.success("Autenticación exitosa", authResponse));
    }
}
