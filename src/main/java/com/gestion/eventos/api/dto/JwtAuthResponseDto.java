package com.gestion.eventos.api.dto;

import lombok.Data;

/**
 * DTO encargado de representar la respuesta de autenticación
 * que recibe el cliente después de iniciar sesión correctamente.
 *
 * Contiene el token JWT y el tipo de autenticación necesario
 * para enviarlo en futuras solicitudes HTTP.
 */
@Data
public class JwtAuthResponseDto {

    // Token JWT que el cliente utilizará para autenticarse en futuras solicitudes.
    private String accessToken;

    // Tipo de autenticación utilizado para enviar el token mediante la cabecera Authorization.
    private String tokenType = "Bearer ";

    /**
     * Construye la respuesta de autenticación con el token generado.
     *
     * @param accessToken token JWT generado para el usuario autenticado.
     */
    public JwtAuthResponseDto(String accessToken) {
        this.accessToken = accessToken;
    }
}