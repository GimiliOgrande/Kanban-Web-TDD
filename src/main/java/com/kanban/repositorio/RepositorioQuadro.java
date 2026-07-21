package com.kanban.repositorio;

import com.kanban.model.Quadro;
import java.util.Optional;

public interface RepositorioQuadro {
    Quadro salvar(Quadro quadro);
    Optional<Quadro> buscarPorId(Long id);
    void excluir(Long id);
}
