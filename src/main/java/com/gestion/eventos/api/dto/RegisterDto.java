package com.gestion.eventos.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO encargado de transportar los datos necesarios para registrar un nuevo usuario.
 *
 * Representa la información de entrada que recibe el backend durante el proceso
 * de registro.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDto {

    // Nombre de usuario que se utilizará para identificar al usuario en la aplicación.
    private String username;

    // Contraseña proporcionada por el usuario para crear su cuenta.
    private String password;

    // Correo electrónico asociado a la cuenta del usuario.
    private String email;

    // Nombre del usuario que se almacenará como parte de su información personal.
    private String name;
}