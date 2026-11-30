
package com.gestion.eventos.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gestion.eventos.api.domain.Event;

/**
 * Repositorio encargado de gestionar las operaciones de acceso a datos
 * relacionadas con la entidad Event.
 *
 * Spring Data JPA proporciona automáticamente las operaciones
 * necesarias para consultar, guardar, actualizar y eliminar eventos.
 */
public interface EventRepository extends JpaRepository<Event, Long> {

}
