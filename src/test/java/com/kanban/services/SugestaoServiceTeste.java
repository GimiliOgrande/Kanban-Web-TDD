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
public class SugestaoServiceTeste {

    @Mock
    private RepositorioTarefa repositorioTarefa;

    @Mock
    private RepositorioQuadro repositorioQuadro;

    @InjectMocks
    private SugestaoService sugestaoService;

    @BeforeEach
    public void setUp() {
        // Configurações iniciais
    }

    // Casos de teste serão definidos aqui durante o desenvolvimento TDD
}
