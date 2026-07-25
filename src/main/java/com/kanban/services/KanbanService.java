package com.kanban.services;

import com.kanban.exceptions.TamanhoLimiteExcedidoException;
import com.kanban.exceptions.TarefaNaoEncontradaException;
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

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título é obrigatório.");
        }

        Tarefa tarefa = new Tarefa(
                null,
                titulo,
                descricao,
                StatusTarefa.A_FAZER,
                quadroId,
                null
        );

        return repositorioTarefa.salvar(tarefa);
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

    public Tarefa atualizarTarefa(Long idTarefa, String novoTitulo, String novaDescricao) {
        // 1. Busca a tarefa no banco de dados. Se não achar, lança exceção.
        Tarefa tarefa = repositorioTarefa.buscarPorId(idTarefa)
                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa com ID " + idTarefa + " não encontrada."));

        // 2. Valida o tamanho do título (Regra de Negócio que aciona a exceção do Teste 5.3)
        // O limite de 100 caracteres é um exemplo; ajuste conforme sua regra real.
        if (novoTitulo != null && novoTitulo.length() > 100) {
            throw new TamanhoLimiteExcedidoException("O título excede o limite de caracteres permitido.");
        }

        // 3. Aplica as alterações no objeto em memória
        tarefa.setTitulo(novoTitulo);
        tarefa.setDescricao(novaDescricao);

        // 4. Salva e retorna a tarefa atualizada
        return repositorioTarefa.salvar(tarefa);
    }
}
