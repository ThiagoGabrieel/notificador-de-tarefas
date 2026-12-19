package com.thiagodev.notificador_de_tarefas.controller.dto;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        String senha
) {
}
