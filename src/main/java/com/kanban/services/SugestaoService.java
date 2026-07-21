package com.kanban.services;

import com.kanban.repositorio.RepositorioQuadro;
import com.kanban.repositorio.RepositorioTarefa;
import java.util.Collections;
import java.util.List;

public class SugestaoService {
    private final RepositorioTarefa repositorioTarefa;
    private final RepositorioQuadro repositorioQuadro;

    public SugestaoService(RepositorioTarefa repositorioTarefa, RepositorioQuadro repositorioQuadro) {
        this.repositorioTarefa = repositorioTarefa;
        this.repositorioQuadro = repositorioQuadro;
    }

    public List<String> obterSugestoesAutomatizadas(Long quadroId) {
        // Implementar via TDD
        return Collections.emptyList();
    }

    public RepositorioTarefa getRepositorioTarefa() {
        return repositorioTarefa;
    }

    public RepositorioQuadro getRepositorioQuadro() {
        return repositorioQuadro;
    }
}
