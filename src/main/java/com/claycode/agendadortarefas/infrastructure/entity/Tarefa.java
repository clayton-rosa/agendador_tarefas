package com.claycode.agendadortarefas.infrastructure.entity;

import com.claycode.agendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document("tarefa")
public class Tarefa {

    @Id
    private String id;
    private String nomeTarefa;
    private String descricao;
    private LocalDateTime dataEvento;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAlteracao;
    private String emailUsuario;
    private StatusNotificacaoEnum statusNotificacaoEnum;
}
