# Kanban-Web-TDD

Este é um projeto de **Kanban Web** desenvolvido utilizando a metodologia de **TDD (Test-Driven Development)** em Java. O principal objetivo do projeto é aplicar os conceitos de desenvolvimento guiado por testes para construir um sistema robusto, confiável e bem estruturado de gerenciamento de tarefas.

---

## 👥 Equipe de Desenvolvimento

O projeto foi concebido e implementado pela equipe:

*   **Kauã Vidal**
*   **Gustavo Rodrigues**
*   **Miguel Angelo**
*   **Pedro Augusto**
*   **Ramon Alves**

---

## 🛠️ Tecnologias Utilizadas

*   **Linguagem:** Java 17
*   **Gerenciador de Dependências:** Maven
*   **Framework de Testes:** JUnit Jupiter (JUnit 5.11.0)
*   **Framework de Simulações (Mocking):** Mockito (5.12.0)

---

## 📁 Estrutura do Projeto

O código-fonte segue a estrutura padrão do Maven:

```text
Kanban-Web-TDD/
│
├── src/
│   ├── main/java/com/kanban/
│   │   ├── exceptions/      # Exceções personalizadas do sistema
│   │   ├── model/           # Entidades de domínio (Tarefa, Quadro, Usuario, etc.)
│   │   ├── repositorio/     # Interfaces de repositório e persistência de dados
│   │   └── services/        # Regras de negócio e lógica do Kanban (KanbanService, UsuarioService, etc.)
│   │
│   └── test/java/com/kanban/
│       ├── model/           # Testes unitários das entidades de domínio
│       └── services/        # Testes unitários e de integração dos serviços com JUnit e Mockito
│
└── pom.xml                  # Configurações do projeto e dependências Maven
```

---

## 🚀 Como Executar o Projeto e os Testes

Como o projeto utiliza o Maven para o gerenciamento de dependências e automação de builds, você pode facilmente compilar o código e executar a suíte de testes.

### Pré-requisitos
*   Java JDK 17 ou superior instalado.
*   Maven instalado e configurado nas variáveis de ambiente.

### Passos para Execução:

1.  **Clonar o repositório:**
    ```bash
    git clone https://github.com/GimiliOgrande/Kanban-Web-TDD.git
    cd Kanban-Web-TDD
    ```

2.  **Compilar o projeto:**
    ```bash
    mvn clean compile
    ```

3.  **Executar os testes automatizados (TDD):**
    ```bash
    mvn test
    ```
    Isso iniciará o runner do JUnit 5 e executará todos os testes especificados na pasta `src/test/java`.

---

## 🧪 Práticas de TDD Adotadas

O desenvolvimento deste sistema baseia-se no ciclo clássico do **Red-Green-Refactor**:
1.  **Red:** Escrever um teste unitário para o comportamento desejado que inicialmente falha.
2.  **Green:** Escrever a menor quantidade de código de produção necessária para fazer o teste passar.
3.  **Refactor:** Refatorar o código para melhorar sua estrutura, legibilidade e design, garantindo que todos os testes continuem passando.
