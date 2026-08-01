package com.kanban.services;

import com.kanban.model.Usuario;
import com.kanban.repositorio.RepositorioUsuario;

import java.util.Optional;

public class UsuarioService {
    private final RepositorioUsuario repositorioUsuario;
    private final NotificacaoService notificacaoService;

    public UsuarioService(RepositorioUsuario repositorioUsuario, NotificacaoService notificacaoService) {
        this.repositorioUsuario = repositorioUsuario;
        this.notificacaoService = notificacaoService;
    }

    public Usuario cadastrarUsuario(Usuario usuario) {
        // Verifica se já existe um usuário com o mesmo e-mail
        Optional<Usuario> usuarioExistente = repositorioUsuario.buscarPorEmail(usuario.getEmail());

        if (usuarioExistente.isPresent()) {
            throw new IllegalArgumentException("E-mail já está em uso.");
        }

        // Se o e-mail estiver livre, salva no repositório
        return repositorioUsuario.salvar(usuario);
    }

    public boolean logarUsuario(String email, String senha) {

        Optional<Usuario> usuario = repositorioUsuario.buscarPorEmail(email);

        if (usuario.isEmpty()) {
            return false;
        }

        return usuario.get().getSenha().equals(senha);
    }

    public void logoutUsuario(Long usuarioId) {
        Usuario usuario = repositorioUsuario.buscarPorId(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        usuario.setLogado(false);
        repositorioUsuario.salvar(usuario);    }

    public RepositorioUsuario getRepositorioUsuario() {
        return repositorioUsuario;
    }

    public NotificacaoService getNotificacaoService() {
        return notificacaoService;
    }
}
