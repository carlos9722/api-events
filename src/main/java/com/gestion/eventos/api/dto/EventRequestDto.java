
package com.gestion.eventos.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

/**
 * DTO encargado de representar los datos que el cliente envía
 * para crear o actualizar un evento.
 *
 * Define las validaciones necesarias para garantizar que los datos
 * recibidos cumplan con los requisitos mínimos de la aplicación.
 */
@Data // Lombok genera automáticamente getters, setters, equals, hashCode y toString.
public class EventRequestDto {

    @NotBlank(message = "El nombre del evento no puede estar vacío.") // Rechaza valores nulos, vacíos o que contengan únicamente espacios.
    private String name;

    @NotNull(message = "La fecha no puede ser nula.") // Garantiza que la fecha sea obligatoria y no tenga un valor null.
    private LocalDate date;

    @NotBlank(message = "La ubicación no puede estar vacía.") // Rechaza ubicaciones nulas, vacías o que contengan únicamente espacios.
    private String location;
}
