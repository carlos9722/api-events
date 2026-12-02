package com.gestion.eventos.api.controller;

import com.gestion.eventos.api.domain.Role;
import com.gestion.eventos.api.domain.User;
import com.gestion.eventos.api.dto.JwtAuthResponseDto;
import com.gestion.eventos.api.dto.LoginDto;
import com.gestion.eventos.api.dto.RegisterDto;
import com.gestion.eventos.api.mapper.UserMapper;
import com.gestion.eventos.api.repository.RoleRepository;
import com.gestion.eventos.api.repository.UserRepository;
import com.gestion.eventos.api.security.jwt.JwtGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

/**
 * Controlador encargado de gestionar los procesos de autenticación y registro de usuarios.
 *
 * Expone los endpoints para iniciar sesión mediante credenciales y registrar
 * nuevos usuarios en la aplicación.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    // Gestiona el proceso de autenticación validando las credenciales del usuario.
    private final AuthenticationManager authenticationManager;

    // Permite generar el token JWT una vez autenticado el usuario.
    private final JwtGenerator jwtGenerator;

    // Permite consultar y almacenar usuarios en la base de datos.
    private final UserRepository userRepository;

    // Permite consultar los roles disponibles en el sistema.
    private final RoleRepository roleRepository;

    // Codifica las contraseñas antes de almacenarlas para evitar guardar texto plano.
    private final PasswordEncoder passwordEncoder;

    // Convierte los DTO de entrada en entidades del dominio de la aplicación.
    private final UserMapper userMapper;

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

    /**
     * Registra un nuevo usuario en la aplicación.
     *
     * Verifica que el username y el email no estén registrados,
     * convierte los datos recibidos en una entidad User, codifica su contraseña
     * y asigna el rol predeterminado antes de almacenarlo en la base de datos.
     *
     * @param registerDto objeto que contiene los datos necesarios para registrar al usuario.
     * @return respuesta HTTP 400 si el username o email ya existen,
     *         o HTTP 201 si el usuario se registra correctamente.
     */
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterDto registerDto) {

        // Comprueba que el nombre de usuario no esté asociado a otro registro.
        if(userRepository.existsByUsername(registerDto.getUsername())) {
            return new ResponseEntity<>("Nombre de usuario, ya existe...", HttpStatus.BAD_REQUEST);
        }

        // Comprueba que el correo electrónico no esté asociado a otro registro.
        if(userRepository.existsByEmail(registerDto.getEmail())) {
            return new ResponseEntity<>("Email de usuario, ya existe...", HttpStatus.BAD_REQUEST);
        }

        // Convierte los datos del DTO en una entidad User para trabajar con el modelo de dominio.
        User user = userMapper.registerDtoToUser(registerDto);

        // Codifica la contraseña antes de almacenarla para proteger las credenciales del usuario.
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        // Busca el rol predeterminado para los usuarios registrados.
        // Si no existe, interrumpe el proceso porque no se puede asignar un rol inexistente.
        Role roles = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() ->
                        new RuntimeException("Error, El rol de usuario no existe")
                );

        // Asigna el rol encontrado al usuario para establecer sus permisos iniciales.
        user.setRoles(Collections.singleton(roles));

        // Persiste el nuevo usuario en la base de datos.
        userRepository.save(user);

        // Confirma que el usuario fue creado correctamente mediante HTTP 201 (Created).
        return new ResponseEntity<>("Usuario registrado...", HttpStatus.CREATED);
    }

}