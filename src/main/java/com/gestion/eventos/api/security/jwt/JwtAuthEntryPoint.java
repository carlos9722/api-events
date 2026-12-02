package com.gestion.eventos.api.security.jwt;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Gestiona los intentos de acceso a recursos protegidos por parte de usuarios
 * que no están autenticados.
 *
 * Devuelve una respuesta HTTP 401 (Unauthorized) cuando Spring Security
 * detecta un problema de autenticación.
 */
@Component
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {

    /**
     * Se ejecuta cuando un usuario intenta acceder a un recurso protegido
     * sin proporcionar credenciales válidas.
     *
     * @param request solicitud HTTP realizada por el cliente.
     * @param response respuesta HTTP que se enviará al cliente.
     * @param authException excepción que contiene el motivo del fallo de autenticación.
     * @throws IOException si ocurre un error al escribir la respuesta HTTP.
     * @throws ServletException si ocurre un error durante el procesamiento de la solicitud.
     */
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {

        // Devuelve HTTP 401 indicando que el usuario no está autenticado.
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, authException.getMessage());

    }
}