
package com.gestion.eventos.api.dto;

import lombok.Data;

import java.time.LocalDate;

/**
 * DTO encargado de representar la información de un evento
 * que se enviará como respuesta desde la API.
 *
 * Permite controlar qué datos de la entidad Event
 * se exponen al cliente sin entregar directamente la entidad.
 */
@Data // Lombok genera automáticamente getters, setters, equals, hashCode y toString.
public class EventResponseDto {

    // Identificador único del evento.
    private Long id;

    // Nombre del evento que se expondrá en la respuesta.
    private String name;

    // Fecha programada para la realización del evento.
    private LocalDate date;

    // Ubicación donde se llevará a cabo el evento.
    private String location;
}
