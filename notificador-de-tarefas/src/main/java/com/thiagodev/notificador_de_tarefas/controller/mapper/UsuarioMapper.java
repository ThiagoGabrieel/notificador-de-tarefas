package com.thiagodev.notificador_de_tarefas.controller.mapper;

import com.thiagodev.notificador_de_tarefas.controller.dto.UsuarioRequestDTO;
import com.thiagodev.notificador_de_tarefas.controller.dto.UsuarioResponseDTO;
import com.thiagodev.notificador_de_tarefas.domain.entity.UsuarioEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    UsuarioResponseDTO paraDto(UsuarioEntity entity);
    UsuarioEntity paraEntity(UsuarioRequestDTO request);
}
