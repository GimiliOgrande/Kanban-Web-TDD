package com.kanban.services;

import com.kanban.exceptions.TamanhoLimiteExcedidoException;
import com.kanban.model.StatusTarefa;
import com.kanban.model.Tarefa;
import com.kanban.repositorio.RepositorioQuadro;
import com.kanban.repositorio.RepositorioTarefa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class KanbanServiceTeste {

    @Mock
    private RepositorioTarefa repositorioTarefa;

    @Mock
    private RepositorioQuadro repositorioQuadro;

    @Mock
    private NotificacaoService notificacaoService;

    @InjectMocks
    private KanbanService kanbanService;
    private Tarefa tarefaExistente;

    @BeforeEach
    public void setUp() {
        // Configurações iniciais para os testes
        tarefaExistente = new Tarefa(
                1L,
                "Título Antigo",
                "Descrição Antiga",
                StatusTarefa.A_FAZER,
                1L,
                LocalDate.now().plusDays(5)
        );
    }

    // Os casos de teste reais serão implementados aqui durante o TDD

    // Caso de Teste 5.1: Válido (Principal)
    @Test
    public void atualizarTarefa_ComDadosValidos_DeveSalvarComSucesso() {
        // Arrange (Preparação)
        Long idTarefa = 1L;
        String novoTitulo = "Novo Título da Tarefa";
        String novaDescricao = "Nova Descrição detalhada";

        // O repositório mockado retorna a tarefa existente
        when(repositorioTarefa.buscarPorId(idTarefa)).thenReturn(Optional.of(tarefaExistente));

        // Simula o comportamento do save retornando a própria tarefa
        when(repositorioTarefa.salvar(any(Tarefa.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act (Ação)
        // Obs: Assumindo que o método atualizarTarefa recebe os dados diretamente (ou um DTO adaptado)
        Tarefa tarefaAtualizada = kanbanService.atualizarTarefa(idTarefa, novoTitulo, novaDescricao);

        // Assert (Verificação)
        // Verifica se o método salvar foi executado com sucesso
        verify(repositorioTarefa, times(1)).salvar(any(Tarefa.class));

        // Confirma se os dados foram alterados corretamente
        assertEquals(novoTitulo, tarefaAtualizada.getTitulo());
        assertEquals(novaDescricao, tarefaAtualizada.getDescricao());
    }

    // Caso de Teste 5.3: Erro (Exceção)
    @Test
    public void atualizarTarefa_ComTituloExcedendoLimite_DeveLancarExcecao() {
        // Arrange (Preparação)
        Long idTarefa = 1L;
        // Simulando um título que excede o limite estabelecido pela regra de negócio
        String tituloMuitoLongo = "Este é um título extremamente longo que definitivamente ultrapassa o limite de caracteres permitido pela regra de negócio do sistema Kanban Web";
        String descricao = "Descrição normal";

        // O repositório retorna a tarefa existente
        when(repositorioTarefa.buscarPorId(idTarefa)).thenReturn(Optional.of(tarefaExistente));

        // Act & Assert (Ação e Verificação)
        // Lança TamanhoLimiteExcedidoException e as alterações não são mantidas
        assertThrows(TamanhoLimiteExcedidoException.class, () -> {
            kanbanService.atualizarTarefa(idTarefa, tituloMuitoLongo, descricao);
        });

        // Verifica que o método save() NUNCA foi chamado devido à falha de validação
        verify(repositorioTarefa, never()).salvar(any(Tarefa.class));
    }

    @Test
    public void criarTarefa_ComDadosValidos_DeveSalvarComSucesso() {

        String titulo = "Implementar Login";
        String descricao = "Criar tela de login";
        Long quadroId = 1L;

        when(repositorioTarefa.salvar(any(Tarefa.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa tarefa =
                kanbanService.criarTarefa(titulo, descricao, quadroId);

        assertNotNull(tarefa);
        assertEquals(titulo, tarefa.getTitulo());
        assertEquals(descricao, tarefa.getDescricao());
        assertEquals(StatusTarefa.A_FAZER, tarefa.getStatus());

        verify(repositorioTarefa, times(1))
                .salvar(any(Tarefa.class));
    }

    @Test
    public void criarTarefa_SemTitulo_DeveLancarExcecao() {

        String titulo = "";
        String descricao = "Descrição";
        Long quadroId = 1L;

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    kanbanService.criarTarefa(
                            titulo,
                            descricao,
                            quadroId
                    );
                });

        assertEquals("Título é obrigatório.", exception.getMessage());

        verify(repositorioTarefa, never())
                .salvar(any(Tarefa.class));
    }
}
