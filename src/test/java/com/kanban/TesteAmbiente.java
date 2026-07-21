package com.kanban;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

import com.kanban.repositorio.RepositorioTarefa;
import org.junit.jupiter.api.Test;

public class TesteAmbiente {

    @Test
    public void testarConfiguracaoJUnitEMockito() {
        RepositorioTarefa mockRepository = mock(RepositorioTarefa.class);
        assertNotNull(mockRepository, "O Mockito deve ser capaz de criar mocks de interfaces.");
    }
}
