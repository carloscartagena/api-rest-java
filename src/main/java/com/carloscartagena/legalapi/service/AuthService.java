package com.carloscartagena.legalapi.service;

import com.carloscartagena.legalapi.dto.AuthRequest;
import com.carloscartagena.legalapi.dto.AuthResponse;
import com.carloscartagena.legalapi.dto.RegisterRequest;
import com.carloscartagena.legalapi.exception.DuplicateResourceException;
import com.carloscartagena.legalapi.model.User;
import com.carloscartagena.legalapi.repository.UserRepository;
import com.carloscartagena.legalapi.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Servicio de autenticación y registro de usuarios.
 * Gestiona el registro de nuevos usuarios, login y generación de tokens JWT.
 * Utiliza BCrypt para el hash de contraseñas.
 *
 * @author Carlos Cartagena Álvarez
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /**
     * Registra un nuevo usuario en el sistema.
     * Verifica que el email no esté duplicado, encripta la contraseña y genera el token JWT.
     *
     * @param request datos de registro del nuevo usuario
     * @return respuesta con token JWT y datos del usuario
     * @throws DuplicateResourceException si el email ya está registrado
     */
    public AuthResponse register(RegisterRequest request) {
        // Verificar que el email no esté en uso
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Usuario", "email", request.getEmail());
        }

        // Crear el nuevo usuario
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .address(request.getAddress())
                .role(request.getRole() != null ? request.getRole() : User.Role.USER)
                .active(true)
                .build();

        userRepository.save(user);

        // Generar token JWT
        String jwtToken = jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(jwtToken)
                .email(user.getEmail())
                .role(user.getRole().name())
                .fullName(user.getFirstName() + " " + user.getLastName())
                .build();
    }

    /**
     * Autentica un usuario existente y genera un nuevo token JWT.
     *
     * @param request credenciales de acceso (email y contraseña)
     * @return respuesta con token JWT y datos del usuario
     */
    public AuthResponse authenticate(AuthRequest request) {
        // Autenticar con Spring Security
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Obtener el usuario autenticado
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow();

        // Generar token JWT
        String jwtToken = jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(jwtToken)
                .email(user.getEmail())
                .role(user.getRole().name())
                .fullName(user.getFirstName() + " " + user.getLastName())
                .build();
    }
}
