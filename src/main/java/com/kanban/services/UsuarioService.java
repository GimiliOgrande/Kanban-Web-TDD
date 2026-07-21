package com.kanban.services;

import com.kanban.model.Usuario;
import com.kanban.repositorio.RepositorioUsuario;

public class UsuarioService {
    private final RepositorioUsuario repositorioUsuario;
    private final NotificacaoService notificacaoService;

    public UsuarioService(RepositorioUsuario repositorioUsuario, NotificacaoService notificacaoService) {
        this.repositorioUsuario = repositorioUsuario;
        this.notificacaoService = notificacaoService;
    }

    public Usuario cadastrarUsuario(Usuario usuario) {
        // Implementar via TDD
        return null;
    }

    public boolean logarUsuario(String email, String senha) {
        // Implementar via TDD
        return false;
    }

    public void logoutUsuario(Long usuarioId) {
        // Implementar via TDD
    }

    public RepositorioUsuario getRepositorioUsuario() {
        return repositorioUsuario;
    }

    public NotificacaoService getNotificacaoService() {
        return notificacaoService;
    }
}
