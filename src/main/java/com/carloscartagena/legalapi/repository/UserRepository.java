package com.carloscartagena.legalapi.repository;

import com.carloscartagena.legalapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio JPA para la entidad Usuario.
 * Proporciona métodos de acceso a datos para la gestión de usuarios.
 *
 * @author Carlos Cartagena Álvarez
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Busca un usuario por su dirección de email.
     *
     * @param email dirección de correo electrónico
     * @return usuario encontrado o vacío
     */
    Optional<User> findByEmail(String email);

    /**
     * Verifica si existe un usuario con el email proporcionado.
     *
     * @param email dirección de correo electrónico
     * @return true si el email ya está registrado
     */
    Boolean existsByEmail(String email);
}
