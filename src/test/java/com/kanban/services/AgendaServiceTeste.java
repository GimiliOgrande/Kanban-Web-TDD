package com.kanban.services;

import com.kanban.repositorio.RepositorioTarefa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AgendaServiceTeste {

    @Mock
    private RepositorioTarefa repositorioTarefa;

    @InjectMocks
    private AgendaService agendaService;

    @BeforeEach
    public void setUp() {
        // Configurações iniciais
    }

    // Casos de teste serão definidos aqui durante o desenvolvimento TDD
}
