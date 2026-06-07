package com.carloscartagena.legalapi.exception;

/**
 * Excepción lanzada cuando se intenta crear un recurso que ya existe.
 * Retorna HTTP 409 (Conflict) al cliente.
 *
 * @author Carlos Cartagena Álvarez
 */
public class DuplicateResourceException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado.
     *
     * @param message mensaje descriptivo del error
     */
    public DuplicateResourceException(String message) {
        super(message);
    }

    /**
     * Constructor con nombre del recurso y valor duplicado.
     *
     * @param resourceName nombre del recurso (ej: "Usuario")
     * @param fieldName    nombre del campo duplicado (ej: "email")
     * @param fieldValue   valor duplicado
     */
    public DuplicateResourceException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s ya existe con %s: '%s'", resourceName, fieldName, fieldValue));
    }
}
