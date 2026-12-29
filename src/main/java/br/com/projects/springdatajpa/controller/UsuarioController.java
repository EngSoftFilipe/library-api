package br.com.projects.springdatajpa.controller;

import br.com.projects.springdatajpa.controller.dto.UsuarioDTO;
import br.com.projects.springdatajpa.controller.mappers.UsuarioMapper;
import br.com.projects.springdatajpa.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void salvar(@RequestBody UsuarioDTO dto){
        var usuario = mapper.toEntity(dto);
        usuarioService.salvar(usuario);
    }
}
