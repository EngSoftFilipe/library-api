package br.com.projects.springdatajpa.controller.dto;

import java.util.List;

public record UsuarioDTO(String login, String senha, List<String> roles) {

    @Override
    public String toString() {
        return "UsuarioDTO[login=" + login + ", roles=" + roles + "]";
    }
}
