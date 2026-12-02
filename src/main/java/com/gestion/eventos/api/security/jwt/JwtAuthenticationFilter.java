package com.gestion.eventos.api.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro encargado de autenticar las solicitudes HTTP mediante tokens JWT.
 *
 * Extrae el token de la cabecera Authorization, verifica su validez
 * y establece la autenticación del usuario en el contexto de seguridad
 * de Spring Security.
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // Permite validar los tokens JWT y extraer la información del usuario.
    private final JwtGenerator jwtGenerator;

    // Permite recuperar los datos y permisos del usuario a partir de su username.
    private final UserDetailsService userDetailsService;

    /**
     * Intercepta las solicitudes HTTP para comprobar si contienen un JWT válido.
     *
     * Si el token es válido y todavía no existe una autenticación en el contexto
     * de seguridad, registra al usuario como autenticado.
     *
     * @param request solicitud HTTP recibida.
     * @param response respuesta HTTP asociada a la solicitud.
     * @param filterChain cadena de filtros que permite continuar el procesamiento.
     * @throws ServletException si ocurre un error durante el procesamiento del filtro.
     * @throws IOException si ocurre un error de entrada o salida.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Extrae el JWT enviado por el cliente en la cabecera Authorization.
        String token = getJwtFromRequest(request);

        // Comprueba que exista un token, que sea válido y que todavía no haya
        // un usuario autenticado en el contexto de seguridad.
        if(StringUtils.hasText(token) && jwtGenerator.validateToken(token)
            && SecurityContextHolder.getContext().getAuthentication()==null
        ){

            // Obtiene el username almacenado en el subject del JWT.
            String username = jwtGenerator.getUsernameFromJwt(token);

            // Recupera los datos del usuario y sus permisos desde el sistema de autenticación.
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // Construye el objeto de autenticación con el usuario y sus autoridades.
            // El password se establece en null porque no es necesario para esta autenticación JWT.
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities()
            );

            // Agrega información de la solicitud HTTP, como los datos de la conexión.
            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            // Registra la autenticación para que Spring Security reconozca al usuario
            // durante el procesamiento de la solicitud actual.
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        }

        // Continúa con los siguientes filtros o con el recurso solicitado.
        filterChain.doFilter(request, response);

    }

    /**
     * Extrae el token JWT de la cabecera Authorization.
     *
     * Espera que el cliente envíe el token utilizando el esquema Bearer.
     *
     * @param request solicitud HTTP de la cual se obtiene la cabecera.
     * @return JWT sin el prefijo "Bearer ", o null si la cabecera no contiene un token válido.
     */
    private String getJwtFromRequest(HttpServletRequest request) {

        // Obtiene el valor de la cabecera Authorization.
        String bearerToken = request.getHeader("Authorization");

        // Comprueba que la cabecera tenga contenido y utilice el esquema Bearer.
        if(StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {

            // Elimina el prefijo "Bearer " para obtener únicamente el JWT.
            return bearerToken.substring(7);
        }

        // Si no existe un token con el formato esperado, devuelve null.
        return null;
    }
}