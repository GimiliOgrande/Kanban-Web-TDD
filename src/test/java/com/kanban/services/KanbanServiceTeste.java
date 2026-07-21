package com.kanban.services;

import com.kanban.repositorio.RepositorioQuadro;
import com.kanban.repositorio.RepositorioTarefa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class KanbanServiceTeste {

    @Mock
    private RepositorioTarefa repositorioTarefa;

    @Mock
    private RepositorioQuadro repositorioQuadro;

    @Mock
    private NotificacaoService notificacaoService;

    @InjectMocks
    private KanbanService kanbanService;

    @BeforeEach
    public void setUp() {
        // Configurações iniciais para os testes
    }

    // Os casos de teste reais serão implementados aqui durante o TDD
}
