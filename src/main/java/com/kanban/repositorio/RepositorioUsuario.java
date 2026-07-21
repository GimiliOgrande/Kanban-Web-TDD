package com.kanban.repositorio;

import com.kanban.model.Usuario;
import java.util.Optional;

public interface RepositorioUsuario {
    Usuario salvar(Usuario usuario);
    Optional<Usuario> buscarPorId(Long id);
    Optional<Usuario> buscarPorEmail(String email);
    void excluir(Long id);
}
