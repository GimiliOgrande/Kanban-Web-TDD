package com.kanban.services;

import com.kanban.model.Tarefa;
import com.kanban.repositorio.RepositorioTarefa;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class AgendaService {
    private final RepositorioTarefa repositorioTarefa;

    public AgendaService(RepositorioTarefa repositorioTarefa) {
        this.repositorioTarefa = repositorioTarefa;
    }

    public List<Tarefa> obterTarefasEntreDatas(Long quadroId, LocalDate inicio, LocalDate fim) {
        // Implementar via TDD
        return Collections.emptyList();
    }

    public RepositorioTarefa getRepositorioTarefa() {
        return repositorioTarefa;
    }
}
