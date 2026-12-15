package com.claycode.agendadortarefas.infrastructure.security;


import com.claycode.agendadortarefas.business.dtos.UsuarioDTO;
import com.claycode.agendadortarefas.infrastructure.client.UsuarioClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl {

    @Autowired
    private UsuarioClient usuarioClient;

    public UserDetails loadUserByUsername(String email, String token) {
        UsuarioDTO dto = usuarioClient.buscarUsuarioPorEmail(email, token);

        return User // Cria e retorna um objeto UserDetails com base no usuário encontrado
                .withUsername(dto.getEmail()) // Define o nome de usuário como o e-mail
                .password(dto.getSenha()) // Define a senha do usuário
                .build(); // Constrói o objeto UserDetails
    }
}
