package com.gestion.eventos.api.security;

import com.gestion.eventos.api.security.jwt.JwtAuthEntryPoint;
import com.gestion.eventos.api.security.jwt.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configura los mecanismos de seguridad de la aplicación mediante Spring Security.
 *
 * Define las reglas de acceso a los endpoints, la autenticación mediante JWT,
 * la gestión de sesiones y el cifrado de contraseñas.
 */
@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

    // Servicio encargado de recuperar los datos de los usuarios para autenticarlos.
    private final UserDetailsService userDetailsService;

    // Gestiona las respuestas HTTP 401 cuando ocurre un error de autenticación.
    private final JwtAuthEntryPoint jwtAuthEntryPoint;

    // Intercepta las solicitudes HTTP y establece la autenticación mediante JWT.
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * Configura la cadena de filtros y las reglas de seguridad HTTP.
     *
     * Define qué endpoints son públicos, cuáles requieren autenticación
     * y cómo Spring Security debe gestionar las solicitudes.
     *
     * @param http objeto utilizado para configurar la seguridad HTTP.
     * @return cadena de filtros de seguridad configurada.
     * @throws Exception si ocurre un error durante la configuración.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // Deshabilita CSRF porque la aplicación utiliza autenticación JWT
                // sin mantener sesiones de usuario en el servidor.
                .csrf(AbstractHttpConfigurer::disable)

                // Define el componente encargado de responder ante errores de autenticación.
                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(jwtAuthEntryPoint)
                        )

                // Establece una política sin sesiones HTTP para utilizar autenticación stateless.
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                        )

                // Define las reglas de acceso a los endpoints de la aplicación.
                .authorizeHttpRequests(auth ->
                        auth
                                // Permite acceder a los endpoints de autenticación sin iniciar sesión.
                                .requestMatchers("/api/v1/auth/**").permitAll()

                                // Exige autenticación para cualquier otro endpoint.
                                .anyRequest().authenticated()
                );

        // Ejecuta el filtro JWT antes del filtro estándar de autenticación
        // mediante usuario y contraseña de Spring Security.
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        // Construye y devuelve la cadena de filtros de seguridad.
        return http.build();
    }

    /**
     * Define el algoritmo utilizado para codificar y verificar contraseñas.
     *
     * BCrypt permite almacenar contraseñas de forma segura mediante hashing,
     * evitando guardar las contraseñas originales en la base de datos.
     *
     * @return implementación de BCrypt como codificador de contraseñas.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {

        // Configura BCrypt para generar y verificar hashes de contraseñas.
        return new BCryptPasswordEncoder();
    }

    /**
     * Expone el AuthenticationManager administrado por Spring Security.
     *
     * Este componente coordina el proceso de autenticación de los usuarios,
     * delegando la validación de credenciales en los proveedores configurados.
     *
     * @param authenticationConfiguration configuración de autenticación de Spring.
     * @return administrador de autenticación de Spring Security.
     * @throws Exception si ocurre un error al obtener el administrador.
     */
    @Bean
    public AuthenticationManager authenticationManager
            (AuthenticationConfiguration authenticationConfiguration) throws Exception {

        // Obtiene el AuthenticationManager configurado por Spring Security.
        return authenticationConfiguration.getAuthenticationManager();
    }
}