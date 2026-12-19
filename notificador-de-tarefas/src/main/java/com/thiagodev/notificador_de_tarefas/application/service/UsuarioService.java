package com.thiagodev.notificador_de_tarefas.application.service;

import com.thiagodev.notificador_de_tarefas.controller.dto.UsuarioRequestDTO;
import com.thiagodev.notificador_de_tarefas.controller.dto.UsuarioResponseDTO;
import com.thiagodev.notificador_de_tarefas.controller.mapper.UsuarioMapper;
import com.thiagodev.notificador_de_tarefas.domain.entity.UsuarioEntity;
import com.thiagodev.notificador_de_tarefas.domain.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    @Transactional
    public UsuarioResponseDTO salvar(UsuarioRequestDTO request){
        return mapper.paraDto(repository.save(mapper.paraEntity(request)));
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarId(Long id){
        UsuarioEntity usuarioEncontrado = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));

        return mapper.paraDto(usuarioEncontrado);
    }

    @Transactional
    public UsuarioResponseDTO atualizarEmail(String email,Long id){
        UsuarioEntity usuarioEncontradoEmail = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));

        usuarioEncontradoEmail.setEmail(email);
        return mapper.paraDto(usuarioEncontradoEmail);
    }

    @Transactional
    public UsuarioResponseDTO atualizarSenha(String senha, Long id){
        UsuarioEntity usuarioEncontradoSenha = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));

        usuarioEncontradoSenha.setSenha(senha);
        return mapper.paraDto(usuarioEncontradoSenha);
    }

    @Transactional
    public void DeletarUsuario(Long id){
        if (!repository.existsById(id)){
            throw new IllegalArgumentException("Usuario não encontrado");
        }

        repository.deleteById(id);
    }
}
