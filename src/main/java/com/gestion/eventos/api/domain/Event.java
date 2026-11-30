
package com.gestion.eventos.api.domain;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Representa un evento dentro del sistema.
 *
 * Se utiliza como entidad JPA para almacenar y consultar
 * la información de los eventos en la base de datos.
 */
@Data // Lombok genera automáticamente getters, setters, equals, hashCode y toString.
@Entity // Indica a JPA que esta clase representa una entidad que se almacena en la base de datos.
@Table(name = "events") // Define el nombre de la tabla asociada a esta entidad.
public class Event {

    @Id // Identifica este atributo como la clave primaria de la tabla.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Permite que la base de datos genere automáticamente el identificador.
    private Long id;

    private String name; // Almacena el nombre del evento.

    private LocalDate date; // Almacena la fecha en la que se realizará el evento.

    private String location; // Almacena el lugar donde se llevará a cabo el evento.
}
