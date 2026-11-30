
package com.gestion.eventos.api.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.gestion.eventos.api.domain.Event;
import com.gestion.eventos.api.dto.EventRequestDto;
import com.gestion.eventos.api.dto.EventResponseDto;

/**
 * Define las conversiones entre la entidad Event y sus DTOs.
 *
 * MapStruct genera automáticamente la implementación de esta interfaz,
 * evitando escribir manualmente la asignación de atributos entre objetos.
 */
@Mapper(componentModel = "spring") // Indica a MapStruct que genere la implementación como un componente administrado por Spring.
public interface EventMapper {

    // Convierte los datos recibidos en EventRequestDto en una entidad Event.
    Event toEntity(EventRequestDto eventRequestDto);

    // Convierte una entidad Event en un DTO para devolver información al cliente.
    EventResponseDto toResponseDto(Event event);

    // Convierte una lista de entidades Event en una lista de DTOs de respuesta.
    List<EventResponseDto> toEventResponseDtoList(List<Event> events);
}
