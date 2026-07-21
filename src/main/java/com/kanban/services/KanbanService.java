package com.kanban.services;

import com.kanban.model.Tarefa;
import com.kanban.model.Quadro;
import com.kanban.model.StatusTarefa;
import com.kanban.repositorio.RepositorioTarefa;
import com.kanban.repositorio.RepositorioQuadro;

public class KanbanService {
    private final RepositorioTarefa repositorioTarefa;
    private final RepositorioQuadro repositorioQuadro;
    private final NotificacaoService notificacaoService;

    public KanbanService(RepositorioTarefa repositorioTarefa, 
                         RepositorioQuadro repositorioQuadro, 
                         NotificacaoService notificacaoService) {
        this.repositorioTarefa = repositorioTarefa;
        this.repositorioQuadro = repositorioQuadro;
        this.notificacaoService = notificacaoService;
    }

    public Tarefa criarTarefa(String titulo, String descricao, Long quadroId) {
        // Implementar via TDD
        return null;
    }

    public Tarefa moverTarefa(Long tarefaId, StatusTarefa novoStatus) {
        // Implementar via TDD
        return null;
    }

    public RepositorioTarefa getRepositorioTarefa() {
        return repositorioTarefa;
    }

    public RepositorioQuadro getRepositorioQuadro() {
        return repositorioQuadro;
    }

    public NotificacaoService getNotificacaoService() {
        return notificacaoService;
    }
}
