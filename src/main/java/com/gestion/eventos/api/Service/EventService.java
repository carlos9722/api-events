
package com.gestion.eventos.api.Service;

import com.gestion.eventos.api.domain.Event;
import com.gestion.eventos.api.exception.ResourceNotFoundException;
import com.gestion.eventos.api.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Contiene la lógica de negocio relacionada con la gestión de eventos.
 *
 * Actúa como intermediario entre los controladores y el repositorio,
 * delegando las operaciones de acceso a datos y gestionando las reglas del negocio.
 */
@Service // Indica a Spring que esta clase pertenece a la capa de servicios y debe gestionarse como un componente.
@RequiredArgsConstructor // Lombok genera un constructor con los atributos final para facilitar la inyección de dependencias.
public class EventService implements IEventService {

    // Dependencia encargada de realizar las operaciones de acceso a datos de los eventos.
    private final EventRepository eventRepository;

    @Override // Indica que este método implementa una operación definida en la interfaz IEventService.
    public List<Event> findAll() {
        // Obtiene y devuelve la lista de todos los eventos registrados.
        return eventRepository.findAll();
    }

    @Override
    public Event save(Event event) {
        // Delega al repositorio el almacenamiento del evento y devuelve el resultado.
        return eventRepository.save(event);
    }

    @Override
    public Event findById(Long id) {
        // Busca el evento por su identificador.
        // Si no existe, lanza una excepción indicando que el recurso no fue encontrado.
        return eventRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Evento no encontrado con id: " + id)
        );
    }

    @Override
    public void deleteById(Long id) {
        // Busca primero el evento para comprobar que existe antes de eliminarlo.
        Event eventToDelete = this.findById(id);

        // Elimina el evento encontrado de la base de datos.
        eventRepository.delete(eventToDelete);
    }

}
