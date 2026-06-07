package com.carloscartagena.legalapi.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no se encuentra en el sistema.
 * Retorna HTTP 404 (Not Found) al cliente.
 *
 * @author Carlos Cartagena Álvarez
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado.
     *
     * @param message mensaje descriptivo del error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor con nombre del recurso y su identificador.
     *
     * @param resourceName nombre del recurso (ej: "Documento", "Contrato")
     * @param fieldName    nombre del campo de búsqueda (ej: "id", "email")
     * @param fieldValue   valor del campo buscado
     */
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s no encontrado con %s: '%s'", resourceName, fieldName, fieldValue));
    }
}
