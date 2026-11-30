
package com.gestion.eventos.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
 * Controlador REST encargado de gestionar las solicitudes HTTP relacionadas
 * con los eventos.
 *
 * Recibe las peticiones del cliente, delega las operaciones al servicio
 * correspondiente y devuelve las respuestas utilizando DTOs.
 */
@RestController // Identifica esta clase como un controlador REST que devuelve datos directamente en el cuerpo de la respuesta.
@RequestMapping("/api/v1/events") // Define la ruta base que compartirán todos los endpoints de este controlador.
@RequiredArgsConstructor // Lombok genera un constructor con los atributos final para permitir la inyección de dependencias.
public class EventController {

    // Servicio encargado de ejecutar la lógica de negocio relacionada con los eventos.
    private final IEventService eventService;

    // Mapper encargado de convertir las entidades Event en sus respectivos DTOs y viceversa.
    private final EventMapper eventMapper;

    @GetMapping // Asocia este método con las solicitudes HTTP GET para consultar los eventos.
    public List<EventResponseDto> getAllEvents() {

        // Obtiene todos los eventos mediante la capa de servicios.
        List<Event> events = eventService.findAll();

        // Convierte las entidades obtenidas en DTOs para devolver únicamente los datos que expone la API.
        return eventMapper.toEventResponseDtoList(events);
    }

    @PostMapping // Asocia este método con las solicitudes HTTP POST para registrar un nuevo evento.
    public ResponseEntity<EventResponseDto> createEvent(
            @Valid @RequestBody EventRequestDto requestDto) {

        // Activa las validaciones del DTO y convierte los datos recibidos en una entidad Event.
        Event eventToSave = eventMapper.toEntity(requestDto);

        // Delega al servicio el almacenamiento del nuevo evento y obtiene la entidad guardada.
        Event eventSaved = eventService.save(eventToSave);

        // Convierte la entidad guardada en un DTO para construir la respuesta de la API.
        EventResponseDto responseDto = eventMapper.toResponseDto(eventSaved);

        // Devuelve el evento creado con el estado HTTP 201 CREATED.
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }
}
