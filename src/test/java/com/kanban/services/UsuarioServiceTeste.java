package com.kanban.services;

import com.kanban.repositorio.RepositorioUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTeste {

    @Mock
    private RepositorioUsuario repositorioUsuario;

    @Mock
    private NotificacaoService notificacaoService;

    @InjectMocks
    private UsuarioService usuarioService;

    @BeforeEach
    public void setUp() {
        // Configurações iniciais para testes
    }

    // Casos de teste serão definidos aqui durante o desenvolvimento TDD
}
