
package com.gestion.eventos.api.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

/**
 * Representa la entidad User, encargada de almacenar la información
 * de los usuarios registrados en el sistema.
 *
 * Un usuario puede tener uno o varios roles, y un mismo rol
 * puede estar asociado a diferentes usuarios.
 */
@Data // Genera automáticamente getters, setters, equals, hashCode y toString.
@Entity // Indica a JPA que esta clase representa una entidad persistente.
@Table(name = "users") // Especifica el nombre de la tabla asociada en la base de datos.
public class User {

    @Id // Identifica el atributo como clave primaria de la tabla.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Permite que la base de datos genere automáticamente el ID.
    private Long id;

    private String name; // Almacena el nombre del usuario.
    private String username; // Almacena el nombre de usuario utilizado para identificarse.
    private String email; // Almacena el correo electrónico del usuario.
    private String password; // Almacena la contraseña del usuario.

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    // Define una relación de muchos a muchos: un usuario puede tener varios roles
    // y un mismo rol puede pertenecer a varios usuarios.
    // EAGER carga los roles automáticamente al consultar un usuario.
    // ALL propaga todas las operaciones de persistencia al conjunto de roles.
    @JoinTable(
            name = "users_roles", // Define la tabla intermedia que relaciona usuarios y roles.
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
            // Define la columna que referencia al usuario en la tabla intermedia.
            inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id")
            // Define la columna que referencia al rol en la tabla intermedia.
    )
    private Set<Role> roles = new HashSet<>();
    // Almacena los roles asociados al usuario.
    // HashSet evita elementos duplicados y permite gestionar la colección de roles.
}
