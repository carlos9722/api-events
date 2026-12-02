
package com.gestion.eventos.api.domain;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Representa la entidad Role, encargada de almacenar los roles
 * disponibles dentro del sistema.
 *
 * Se relaciona con la tabla "roles" de la base de datos.
 */
@Data // Genera automáticamente getters, setters, equals, hashCode y toString.
@Entity // Indica a JPA que esta clase representa una entidad persistente.
@Table(name = "roles") // Especifica el nombre de la tabla asociada en la base de datos.
public class Role {

    @Id // Identifica el atributo como clave primaria de la tabla.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Permite que la base de datos genere automáticamente el ID.
    private Long id;

    private String name; // Almacena el nombre del rol.
}
