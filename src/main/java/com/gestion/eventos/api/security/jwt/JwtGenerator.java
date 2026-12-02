package com.gestion.eventos.api.security.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Componente encargado de generar, extraer información y validar tokens JWT.
 *
 * Utiliza el algoritmo HS512 para firmar los tokens y garantizar su integridad.
 */
@Component
public class JwtGenerator {

    // Obtiene la clave secreta desde la configuración de Spring Boot.
    // Esta clave se utiliza para firmar y verificar los tokens JWT.
    @Value("${jwt.secret}")
    private String jwtSecret;

    // Tiempo de validez del token, expresado en milisegundos.
    @Value("${jwt.expiration}")
    private long jwtExpiration;

    /**
     * Construye la clave criptográfica utilizada para firmar y verificar los JWT.
     *
     * Se convierte el secreto a bytes utilizando UTF-8 porque el algoritmo
     * HMAC necesita una clave en formato binario.
     *
     * @return clave secreta compatible con el algoritmo HMAC.
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Genera un token JWT para el usuario autenticado.
     *
     * El token contiene el nombre del usuario, la fecha de emisión
     * y la fecha de expiración. Finalmente, se firma con HS512.
     *
     * @param authentication información del usuario autenticado por Spring Security.
     * @return token JWT firmado.
     */
    public String generateToken(Authentication authentication) {

        // Obtiene el identificador del usuario autenticado.
        String username = authentication.getName();

        // Registra el momento actual para calcular la vigencia del token.
        Date currentDate = new Date();

        // Calcula cuándo dejará de ser válido el token.
        Date expireDate = new Date(currentDate.getTime() + jwtExpiration);

        // Construye el JWT con sus datos principales y aplica la firma digital.
        String token = Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(expireDate)
                .signWith(getSigningKey(), Jwts.SIG.HS512)
                .compact();

        return token;
    }

    /**
     * Extrae el nombre de usuario almacenado en un token JWT.
     *
     * Antes de acceder a su información, verifica que el token tenga
     * una firma válida utilizando la clave secreta de la aplicación.
     *
     * @param token JWT del cual se desea obtener la información.
     * @return nombre de usuario almacenado en el subject del token.
     */
    public String getUsernameFromJwt(String token) {

        // Analiza el token, verifica su firma y obtiene su contenido (claims).
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        // El subject contiene el identificador del usuario.
        return claims.getSubject();
    }

    /**
     * Comprueba si un token JWT es válido.
     *
     * Verifica su estructura, firma y vigencia.
     * Si ocurre algún error durante la validación, captura la excepción
     * correspondiente y devuelve false.
     *
     * @param token JWT que se desea validar.
     * @return true si el token es válido; false en caso contrario.
     */
    public boolean validateToken(String token) {
        try {

            // Intenta analizar el JWT. Si la operación termina correctamente,
            // significa que su estructura, firma y vigencia son válidas.
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);

            return true;

        } catch (MalformedJwtException e) {
            // El token tiene una estructura o formato incorrecto.
            System.out.println("Invalid JWT token: " + e.getMessage());

        } catch (ExpiredJwtException e) {
            // El token superó su fecha de expiración.
            System.out.println("JWT token is expired: " + e.getMessage());

        } catch (UnsupportedJwtException e) {
            // El token utiliza un formato o característica no compatible.
            System.out.println("JWT token is unsupported: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            // El token recibido está vacío o contiene un argumento inválido.
            System.out.println("JWT claims string is empty: " + e.getMessage());

        } catch (SignatureException e) {
            // La firma no coincide con la esperada; el token no supera la verificación.
            System.out.println("Signature validation failed: " + e.getMessage());
        }

        // Si ocurre cualquiera de las excepciones anteriores, el token no es válido.
        return false;
    }
}