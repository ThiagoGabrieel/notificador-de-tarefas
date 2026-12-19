package com.thiagodev.notificador_de_tarefas.controller;

import com.thiagodev.notificador_de_tarefas.application.service.UsuarioService;
import com.thiagodev.notificador_de_tarefas.controller.dto.UsuarioRequestDTO;
import com.thiagodev.notificador_de_tarefas.controller.dto.UsuarioResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Valid
@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuario(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarId(id));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> salvarUsuario(@RequestBody @Valid UsuarioRequestDTO request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id){
        service.DeletarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
