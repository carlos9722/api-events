
package com.gestion.eventos.api.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Centraliza el manejo de excepciones de los controladores de la aplicación.
 *
 * Permite gestionar los errores desde un único lugar y devolver respuestas
 * HTTP estructuradas, facilitando la comunicación de errores al cliente.
 */
@ControllerAdvice // Permite interceptar y gestionar excepciones lanzadas desde los controladores de forma global.
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class) // Indica que este método manejará los errores producidos por validaciones de argumentos.
    public ResponseEntity<Object> handleValidationExceptions(MethodArgumentNotValidException ex) {

        // Almacena los errores de validación utilizando el nombre del campo como clave y el mensaje como valor.
        Map<String, String> errors = new HashMap<>();

        // Recorre los errores de validación y obtiene el nombre del campo y su respectivo mensaje.
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        // Construye el cuerpo de la respuesta HTTP con información general del error y los detalles de validación.
        Map<String, Object> body = new HashMap<>();

        // Agrega el código HTTP correspondiente a una solicitud incorrecta.
        body.put("status", HttpStatus.BAD_REQUEST.value());

        // Describe brevemente el tipo de error ocurrido.
        body.put("error", "Bad request");

        // Proporciona un mensaje general sobre el problema de validación.
        body.put("message", "Errores validación");

        // Incluye los errores específicos encontrados en cada campo del DTO.
        body.put("errors", errors);

        // Devuelve la respuesta al cliente con el cuerpo construido y el estado HTTP 400.
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}
