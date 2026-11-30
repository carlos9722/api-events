
package com.gestion.eventos.api.exception;

/**
 * Excepción personalizada que representa la ausencia de un recurso solicitado.
 *
 * Permite identificar cuándo un recurso, como un evento, no existe
 * en la aplicación.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Construye una excepción con un mensaje descriptivo del error.
     *
     * @param message Mensaje que explica por qué no se encontró el recurso.
     */
    public ResourceNotFoundException(String message) {
        // Envía el mensaje a RuntimeException para conservarlo como información de la excepción.
        super(message);
    }
}
