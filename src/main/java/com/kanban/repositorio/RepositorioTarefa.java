package com.kanban.repositorio;

import com.kanban.model.Tarefa;
import java.util.List;
import java.util.Optional;

public interface RepositorioTarefa {
    Tarefa salvar(Tarefa tarefa);
    Optional<Tarefa> buscarPorId(Long id);
    List<Tarefa> buscarPorQuadroId(Long quadroId);
    void excluir(Long id);
}
