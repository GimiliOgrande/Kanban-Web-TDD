package com.kanban.services;

import com.kanban.model.Usuario;
import com.kanban.repositorio.RepositorioUsuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTeste {

    @Mock
    private RepositorioUsuario repositorioUsuario;

    @Mock
    private NotificacaoService notificacaoService;

    @InjectMocks
    private UsuarioService usuarioService;


    @Test
    void deveCadastrarUsuarioComSucessoQuandoEmailNaoExistir() {
        // Arrange (Preparação)
        Usuario novoUsuario = new Usuario(null, "João", "joao@email.com", "senha123");
        Usuario usuarioSalvo = new Usuario(1L, "João", "joao@email.com", "senha123");

        // Ensinamos o mock para a busca por e-mail
        when(repositorioUsuario.buscarPorEmail("joao@email.com")).thenReturn(Optional.empty());

        // CORREÇÃO AQUI: Usamos any(Usuario.class) para garantir que o mock sempre responda
        when(repositorioUsuario.salvar(any(Usuario.class))).thenReturn(usuarioSalvo);

        // Act (Ação)
        Usuario resultado = usuarioService.cadastrarUsuario(novoUsuario);

        // Assert (Verificação)
        assertNotNull(resultado, "O resultado não pode ser nulo");
        assertNotNull(resultado.getId(), "O usuário retornado deveria ter um ID");
        assertEquals("João", resultado.getNome());

        // Verifica se o método salvar foi chamado
        verify(repositorioUsuario, times(1)).salvar(novoUsuario);
    }

    @Test
    void deveLancarExcecaoQuandoTentarCadastrarEmailJaExistente() {
        // Arrange (Preparação)
        Usuario novoUsuario = new Usuario(null, "Maria", "maria@email.com", "senha123");
        Usuario usuarioJaExistente = new Usuario(2L, "Maria Antiga", "maria@email.com", "senhaVelha");

        // Ensinamos o mock: este e-mail já existe no banco
        when(repositorioUsuario.buscarPorEmail("maria@email.com")).thenReturn(Optional.of(usuarioJaExistente));

        // Act & Assert (Ação e Verificação juntas quando testamos exceções)
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            usuarioService.cadastrarUsuario(novoUsuario);
        });

        // Verificamos a mensagem do erro
        assertEquals("E-mail já está em uso.", exception.getMessage());

        // Garantimos que o repositório NUNCA chamou o método salvar, pois deve ter parado na validação
        verify(repositorioUsuario, never()).salvar(any(Usuario.class));
    }

    @Test
    void deveLogarUsuarioComSucessoQuandoCredenciaisForemValidas() {

        String email = "joao@email.com";
        String senha = "senha123";

        Usuario usuario = new Usuario(
                1L,
                "João",
                email,
                senha
        );

        when(repositorioUsuario.buscarPorEmail(email))
                .thenReturn(Optional.of(usuario));

        boolean resultado = usuarioService.logarUsuario(email, senha);

        assertTrue(resultado);

        verify(repositorioUsuario, times(1))
                .buscarPorEmail(email);
    }

    @Test
    void deveFalharLoginQuandoSenhaEstiverIncorreta() {

        String email = "joao@email.com";
        String senhaCorreta = "senha123";
        String senhaInformada = "senhaErrada";

        Usuario usuario = new Usuario(
                1L,
                "João",
                email,
                senhaCorreta
        );

        when(repositorioUsuario.buscarPorEmail(email))
                .thenReturn(Optional.of(usuario));

        boolean resultado = usuarioService.logarUsuario(email, senhaInformada);

        assertFalse(resultado);

        verify(repositorioUsuario, times(1))
                .buscarPorEmail(email);
    }

    @Test
    public void deveRealizarLogoutComSucessoQuandoUsuarioExistir() {
        // Arrange (Preparar)
        Long usuarioId = 1L;
        Usuario usuario = new Usuario();
        usuario.setLogado(true);

        // Ensina o mock: quando buscar pelo ID 1, retorne o usuário
        when(repositorioUsuario.buscarPorId(usuarioId)).thenReturn(Optional.of(usuario));

        // Act (Agir)
        usuarioService.logoutUsuario(usuarioId);

        // Assert (Verificar)
        // Verifica se o status do usuário mudou para false
        assertFalse(usuario.isLogado());

        // Verifica se o método de salvar foi chamado exatamente 1 vez com este usuário
        verify(repositorioUsuario, times(1)).salvar(usuario);
    }

    @Test
    public void deveLancarExcecaoAoTentarLogoutDeUsuarioInexistente() {
        // Arrange (Preparar)
        Long usuarioId = 99L;

        // Ensina o mock: quando buscar pelo ID 99, retorne vazio
        when(repositorioUsuario.buscarPorId(usuarioId)).thenReturn(Optional.empty());

        // Act & Assert (Agir e Verificar)
        assertThrows(IllegalArgumentException.class, () -> {
            usuarioService.logoutUsuario(usuarioId);
        });

        // Garante que se deu erro, o repositório NUNCA deve tentar salvar nada
        verify(repositorioUsuario, never()).salvar(any(Usuario.class));
    }

}
