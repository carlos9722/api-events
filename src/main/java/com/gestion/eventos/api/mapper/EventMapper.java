
package com.gestion.eventos.api.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.gestion.eventos.api.domain.Event;
import com.gestion.eventos.api.dto.EventRequestDto;
import com.gestion.eventos.api.dto.EventResponseDto;

/**
 * Define las conversiones entre la entidad Event y sus DTOs.
 *
 * MapStruct genera automáticamente la implementación de esta interfaz,
 * evitando realizar manualmente la asignación de atributos entre objetos.
 */
@Mapper(componentModel = "spring") // Permite que Spring administre el mapper como un componente e inyectarlo donde sea necesario.
public interface EventMapper {

    // Convierte los datos de entrada en una entidad Event para trabajar con ella en la capa de negocio.
    Event toEntity(EventRequestDto eventRequestDto);

    // Convierte una entidad Event en un DTO que define los datos expuestos por la API.
    EventResponseDto toResponseDto(Event event);

    // Aplica la conversión a cada elemento de la lista y devuelve una lista de DTOs de respuesta.
    List<EventResponseDto> toEventResponseDtoList(List<Event> events);

    /**
     * Actualiza una entidad existente utilizando los datos recibidos en el DTO.
     *
     * @param dto datos que se utilizarán para actualizar la entidad.
     * @param event entidad existente cuyos atributos serán actualizados.
     */
    void updateEventFromDto(EventRequestDto dto, @MappingTarget Event event);
}
