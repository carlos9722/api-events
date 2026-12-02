
package com.gestion.eventos.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gestion.eventos.api.Service.IEventService;
import com.gestion.eventos.api.domain.Event;
import com.gestion.eventos.api.dto.EventRequestDto;
import com.gestion.eventos.api.dto.EventResponseDto;
import com.gestion.eventos.api.mapper.EventMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Expone los endpoints REST para gestionar los eventos.
 *
 * Recibe las solicitudes HTTP, delega las operaciones al servicio
 * y utiliza DTOs para controlar los datos que entran y salen de la API.
 */
@RestController // Permite que Spring gestione esta clase como controlador REST y convierta sus respuestas en datos HTTP.
@RequestMapping("/api/v1/events") // Define la ruta base compartida por todos los endpoints de eventos.
@RequiredArgsConstructor // Lombok genera el constructor necesario para inyectar las dependencias declaradas como final.
public class EventController {

    // Centraliza el acceso a las operaciones de negocio relacionadas con los eventos.
    private final IEventService eventService;

    // Separa las entidades internas de los DTOs que utiliza la API.
    private final EventMapper eventMapper;

    /**
     * Obtiene todos los eventos registrados.
     *
     * @return lista de eventos en formato de respuesta DTO.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<EventResponseDto>> getAllEvents() {

        // El servicio obtiene las entidades desde la capa de negocio.
        List<Event> events = eventService.findAll();

        // Convierte las entidades Event en DTOs para exponer únicamente los datos definidos por la API.
        List<EventResponseDto> responseDtos = eventMapper.toEventResponseDtoList(events);

        // Devuelve la lista de eventos con el estado HTTP 200 (OK).
        return ResponseEntity.ok(responseDtos);
    }

    /**
     * Registra un nuevo evento.
     *
     * @param requestDto datos del evento recibidos en la solicitud.
     * @return evento creado con estado HTTP 201 (CREATED).
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<EventResponseDto> createEvent(
            @Valid @RequestBody EventRequestDto requestDto) {

        // @RequestBody convierte el JSON recibido en un DTO y @Valid ejecuta sus validaciones.
        Event eventToSave = eventMapper.toEntity(requestDto);

        // El servicio se encarga de guardar el evento y devuelve la entidad persistida.
        Event eventSaved = eventService.save(eventToSave);

        // Se convierte la entidad guardada al formato que la API entrega al cliente.
        EventResponseDto responseDto = eventMapper.toResponseDto(eventSaved);

        // HTTP 201 indica que el recurso fue creado correctamente.
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    /**
     * Busca un evento por su identificador.
     *
     * @param id identificador del evento.
     * @return evento encontrado con estado HTTP 200 (OK).
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<EventResponseDto> getEventById(@PathVariable Long id){

        // @PathVariable obtiene el ID directamente de la URL.
        Event event = eventService.findById(id);

        // Se transforma la entidad en DTO para evitar exponer directamente el modelo interno.
        EventResponseDto responseDto = eventMapper.toResponseDto(event);

        return ResponseEntity.ok(responseDto);
    }

    /**
     * Actualiza los datos de un evento existente.
     *
     * @param id identificador del evento que se desea actualizar.
     * @param requestDto nuevos datos del evento.
     * @return evento actualizado con estado HTTP 200 (OK).
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<EventResponseDto> updateEvent( @PathVariable Long id,
                                                        @Valid @RequestBody EventRequestDto requestDto
    ){

        // Primero se recupera el evento existente para actualizarlo sin crear uno nuevo.
        Event eventToUpdate = eventService.findById(id);

        // Se aplican los datos recibidos sobre la entidad existente.
        eventMapper.updateEventFromDto(requestDto, eventToUpdate);

        // Se guardan los cambios y se obtiene la entidad actualizada.
        Event updateEvent = eventService.save(eventToUpdate);

        // Se devuelve el resultado en formato DTO para mantener el contrato de la API.
        return ResponseEntity.ok(eventMapper.toResponseDto(updateEvent));
    }

    /**
     * Elimina un evento por su identificador.
     *
     * @param id identificador del evento que se desea eliminar.
     * @return respuesta HTTP 204 (NO CONTENT), sin cuerpo de respuesta.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id){

        // Delega al servicio la eliminación del evento identificado.
        eventService.deleteById(id);

        // HTTP 204 confirma la operación sin necesidad de devolver contenido.
        return ResponseEntity.noContent().build();
    }
}
