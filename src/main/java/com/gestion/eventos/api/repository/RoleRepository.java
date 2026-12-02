
package com.gestion.eventos.api.repository;

import com.gestion.eventos.api.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio encargado de gestionar las operaciones de acceso a datos
 * relacionadas con la entidad Role.
 *
 * Hereda las operaciones CRUD de JpaRepository y permite definir
 * consultas personalizadas mediante convenciones de nombres.
 */
public interface RoleRepository extends JpaRepository<Role, Long> {

    // Busca un rol por su nombre.
    // Optional permite representar un resultado que puede existir o no.
    Optional<Role> findByName(String name);
}
