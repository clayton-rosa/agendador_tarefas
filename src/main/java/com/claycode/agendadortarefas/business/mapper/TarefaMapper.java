package com.claycode.agendadortarefas.business.mapper;

import com.claycode.agendadortarefas.business.dtos.TarefaDTO;
import com.claycode.agendadortarefas.infrastructure.entity.Tarefa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefaMapper {

    Tarefa paraTarefa(TarefaDTO dto);

    TarefaDTO paraTarefaDTO(Tarefa entity);
}
