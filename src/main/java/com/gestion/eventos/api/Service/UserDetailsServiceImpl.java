
package com.gestion.eventos.api.Service;

import com.gestion.eventos.api.domain.Role;
import com.gestion.eventos.api.domain.User;
import com.gestion.eventos.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Servicio encargado de proporcionar a Spring Security la información
 * necesaria para identificar y autenticar a los usuarios del sistema.
 *
 * Implementa UserDetailsService para adaptar los usuarios almacenados
 * en la base de datos al formato que requiere Spring Security.
 */
@Service // Registra esta clase como un componente de servicio administrado por Spring.
@RequiredArgsConstructor // Genera un constructor con los atributos final para facilitar la inyección de dependencias.
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    // Permite consultar los usuarios almacenados en la base de datos.

    @Override // Indica que se está implementando un método definido en UserDetailsService.
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Busca al usuario por su nombre de usuario.
        // Si no existe, lanza una excepción que Spring Security utiliza para identificar
        // que las credenciales corresponden a un usuario inexistente.
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuario no encontrado con ese username: " + username));

        // Convierte la información del usuario al formato que Spring Security necesita.
        // Se envían el username, la contraseña almacenada y los roles convertidos en autoridades.
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(), user.getPassword(), mapRolesToAuthorities(user.getRoles())
        );
    }

    // Convierte los roles de la entidad User en autoridades reconocidas por Spring Security.
    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Set<Role> roles) {

        // Recorre los roles, convierte cada uno en una autoridad y recopila los resultados en una lista.
        return roles.stream().map(role ->
                new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());
    }

}
