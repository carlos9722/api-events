package com.gestion.eventos.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gestion.eventos.api.dto.JwtAuthResponseDto;
import com.gestion.eventos.api.dto.LoginDto;
import com.gestion.eventos.api.security.jwt.JwtGenerator;

import lombok.RequiredArgsConstructor;

/**
 * Controlador encargado de gestionar los procesos de autenticación de los usuarios.
 *
 * Expone los endpoints relacionados con el inicio de sesión y la generación
 * de tokens JWT para acceder a los recursos protegidos de la aplicación.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    // Gestiona el proceso de autenticación validando las credenciales del usuario.
    private final AuthenticationManager authenticationManager;

    // Permite generar el token JWT una vez autenticado el usuario.
    private final JwtGenerator jwtGenerator;

    /**
     * Autentica al usuario mediante sus credenciales y genera un token JWT.
     *
     * Si las credenciales son válidas, registra la autenticación en Spring Security
     * y devuelve el token necesario para futuras solicitudes protegidas.
     *
     * @param loginDto objeto que contiene el username y la contraseña del usuario.
     * @return respuesta HTTP 200 con el token JWT generado.
     */
    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponseDto> authenticateUser(@RequestBody LoginDto loginDto) {

        // Envía las credenciales al AuthenticationManager para validar la identidad del usuario.
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
        );

        // Registra al usuario autenticado en el contexto de seguridad de Spring.
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Genera un JWT utilizando la información del usuario autenticado.
        String token = jwtGenerator.generateToken(authentication);

        // Devuelve el token JWT al cliente con el estado HTTP 200 (OK).
        return new ResponseEntity<>(new JwtAuthResponseDto(token), HttpStatus.OK);
    }

}