
package com.gestion.eventos.api.data;

import com.gestion.eventos.api.domain.Role;
import com.gestion.eventos.api.domain.User;
import com.gestion.eventos.api.repository.RoleRepository;
import com.gestion.eventos.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

/**
 * Inicializa los datos básicos de la aplicación cuando Spring Boot inicia.
 *
 * Se encarga de crear los roles y usuarios predeterminados
 * únicamente cuando todavía no existen en la base de datos.
 */
@Component // Registra esta clase como un componente administrado por Spring.
@RequiredArgsConstructor // Genera un constructor con los atributos final para facilitar la inyección de dependencias.
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    // Permite consultar y guardar usuarios en la base de datos.

    private final RoleRepository roleRepository;
    // Permite consultar y guardar roles en la base de datos.

    private final PasswordEncoder passwordEncoder;
    // Permite codificar las contraseñas antes de almacenarlas.

    @Override // Indica que se está implementando el método definido en CommandLineRunner.
    @Transactional // Ejecuta las operaciones del método dentro de una misma transacción.
    public void run(String... args) throws Exception {

        // Busca el rol administrador. Si no existe, lo crea y lo guarda en la base de datos.
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("ROLE_ADMIN");
                    return roleRepository.save(newRole);
                });

        // Busca el rol de usuario normal. Si no existe, lo crea y lo guarda en la base de datos.
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("ROLE_USER");
                    return roleRepository.save(newRole);
                });

        // Comprueba si ya existe un usuario con el username "admin".
        // Si no existe, crea y registra el usuario administrador.
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setName("Administrador");
            admin.setUsername("admin");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin1234"));

            // Asigna al administrador los roles ADMIN y USER.
            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);
            adminRoles.add(userRole);

            admin.setRoles(adminRoles);

            userRepository.save(admin);
            System.out.println("Usuario 'admin' creado.");
        }

        // Comprueba si ya existe un usuario con el username "user".
        // Si no existe, crea y registra un usuario con permisos básicos.
        if (userRepository.findByUsername("user").isEmpty()) {
            User regularUser = new User();
            regularUser.setName("Usuario Normal");
            regularUser.setUsername("user");
            regularUser.setEmail("user@example.com");
            regularUser.setPassword(passwordEncoder.encode("123456")); // Codifica la contraseña antes de almacenarla.

            // Asigna únicamente el rol USER al usuario normal.
            Set<Role> userRoles = new HashSet<>();
            userRoles.add(userRole);
            regularUser.setRoles(userRoles);

            userRepository.save(regularUser);
            System.out.println("Usuario 'user' creado.");
        }

    }
}
