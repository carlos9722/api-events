package com.gestion.eventos.api.repository;

import com.gestion.eventos.api.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio encargado de gestionar las operaciones de acceso a datos
 * relacionadas con la entidad User.
 *
 * Hereda las operaciones CRUD de JpaRepository y permite definir
 * consultas personalizadas mediante convenciones de nombres.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    // Busca un usuario por su nombre de usuario.
    // Optional permite representar un resultado que puede existir o no.
    Optional<User> findByUsername(String username);

    // Comprueba si ya existe un usuario con el nombre de usuario indicado.
    Boolean existsByUsername(String username);

    // Comprueba si ya existe un usuario registrado con el correo electrónico indicado.
    Boolean existsByEmail(String email);
}