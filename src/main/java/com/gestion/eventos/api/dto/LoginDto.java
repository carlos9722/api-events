package com.gestion.eventos.api.dto;

import lombok.Data;

/**
 * DTO encargado de transportar las credenciales del usuario
 * durante el proceso de inicio de sesión.
 *
 * Permite recibir el nombre de usuario y la contraseña
 * enviados por el cliente.
 */
@Data
public class LoginDto {

    // Nombre de usuario utilizado para identificar al usuario en el inicio de sesión.
    private String username;

    // Contraseña proporcionada por el usuario para validar sus credenciales.
    private String password;
}