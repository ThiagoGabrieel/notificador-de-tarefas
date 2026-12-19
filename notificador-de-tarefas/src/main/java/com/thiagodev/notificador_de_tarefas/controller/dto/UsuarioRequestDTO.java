package com.thiagodev.notificador_de_tarefas.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(
        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotBlank(message = "Email é obrigatório")
        @Email
        String email,

        @NotBlank
        @Size(min = 8, max = 20, message = "Senha precisa conter entre 8 a 20 caracteres")
        String senha


) {
}
