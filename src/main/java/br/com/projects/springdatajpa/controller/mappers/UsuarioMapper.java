package br.com.projects.springdatajpa.controller.mappers;

import br.com.projects.springdatajpa.controller.dto.UsuarioDTO;
import br.com.projects.springdatajpa.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);
}
