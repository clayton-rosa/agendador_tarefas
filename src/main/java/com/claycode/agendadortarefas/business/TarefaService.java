package com.claycode.agendadortarefas.business;

import com.claycode.agendadortarefas.business.dtos.TarefaDTO;
import com.claycode.agendadortarefas.business.mapper.TarefaMapper;
import com.claycode.agendadortarefas.infrastructure.entity.Tarefa;
import com.claycode.agendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import com.claycode.agendadortarefas.infrastructure.repository.TarefaRepository;
import com.claycode.agendadortarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final TarefaMapper tarefaMapper;
    private final JwtUtil jwtUtil;

    public TarefaDTO gravarTarefa(TarefaDTO dto, String token) {
        String email = jwtUtil.extractUsername(token.substring(7));
        dto.setEmailUsuario(email);
        dto.setDataCriacao(LocalDateTime.now());
        dto.setStatusNotificacaoEnum(StatusNotificacaoEnum.PENDENTE);
        Tarefa entity = tarefaMapper.paraTarefa(dto);
        return tarefaMapper.paraTarefaDTO(
                tarefaRepository.save(entity)
        );
    }

    public List<TarefaDTO> buscarTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal) {
        return tarefaMapper.paraListaTarefaDTO(
                tarefaRepository.findByDataEventoBetween(dataInicial, dataFinal)
        );
    }

    public List<TarefaDTO> buscarTarefasPorEmail(String token) {
        String email = jwtUtil.extractUsername(token.substring(7));
        return tarefaMapper.paraListaTarefaDTO(
                tarefaRepository.findByEmailUsuario(email)
        );
    }
}
