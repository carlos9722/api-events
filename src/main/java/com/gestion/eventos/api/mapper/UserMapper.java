package com.gestion.eventos.api.mapper;

import com.gestion.eventos.api.domain.User;
import com.gestion.eventos.api.dto.RegisterDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper encargado de convertir los datos de registro (RegisterDto)
 * en una entidad User.
 *
 * Utiliza MapStruct para generar automáticamente la implementación
 * de los métodos de conversión durante la compilación.
 */
@Mapper(componentModel = "spring")
public interface UserMapper {

    /**
     * Convierte un objeto RegisterDto en una entidad User.
     *
     * Los atributos id y password se excluyen de la conversión automática:
     * el identificador será gestionado por la persistencia y la contraseña
     * será codificada posteriormente antes de almacenarse.
     *
     * @param registerDto objeto que contiene los datos enviados durante el registro.
     * @return entidad User construida a partir de los datos del DTO.
     */
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "id", ignore = true)
    User registerDtoToUser(RegisterDto registerDto);
}