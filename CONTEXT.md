# Contexto da Central de Chamados

Aplicação full-stack de portfólio para registrar e acompanhar chamados de TI. Um colaborador abre um chamado e acompanha a resolução. Um técnico consulta a fila, assume chamados e atualiza o status.

## Estrutura do projeto

| Pasta | Tecnologia | Execução local |
| --- | --- | --- |
| [backend](backend/README.md) | Java 27, Spring Boot 4.2, Maven, Spring Data JPA, Hibernate, PostgreSQL e Spring Security | Porta 8080. Pode rodar com PostgreSQL e ser testado por HTTPie ou curl. |
| [frontend](frontend/README.md) | Next.js, TypeScript e App Router previstos | Porta 3000. Poderá usar a API ou dados fictícios durante o desenvolvimento. |

As aplicações ficam no mesmo repositório e têm dependências e comandos próprios. A integração é feita por HTTP com JSON.

## Backend

- O controller recebe requisições e define as respostas HTTP. O service aplica as regras e coordena operações no banco. O repository usa Spring Data JPA.
- Um chamado tem `id` gerado pelo banco, `titulo` obrigatório, `descricao` opcional e `status`. O enum contém `ABERTO`, `EM_ATENDIMENTO` e `RESOLVIDO`.
- Toda criação começa em `ABERTO`. A atualização aplica diretamente o status recebido, inclusive de `ABERTO` para `RESOLVIDO`.
- A API já tem listagem, criação, consulta por ID e atualização de status. O contrato atual está no [README do backend](backend/README.md).
- O Hibernate usa `ddl-auto=update` no ambiente atual. A conclusão do backend inclui migrations versionadas e testes de integração.
- Durante o desenvolvimento, `/api/**` é público. O fluxo final terá autenticação e autorização no servidor. O colaborador consulta os próprios chamados. O técnico consulta a fila, assume chamados e altera o status.
- A fila terá filtro por status e paginação. Ao assumir um chamado, o backend registra o técnico responsável. O histórico registra as mudanças de status.

## Frontend

- A interface terá tela de login, listagem de chamados, formulário de criação e página de detalhes com status. A visão do técnico terá fila, filtros e ações de atendimento.
- Os formulários exibem erros de validação e as telas tratam carregamento, lista vazia, falha de conexão e chamado inexistente.
- O acesso aos chamados ficará em um módulo TypeScript. A URL local da API será configurável e o modo com dados fictícios permitirá trabalhar com o backend desligado.
- A interface será responsiva e usará rótulos de formulário e mensagens compreensíveis. O backend decide quais operações são permitidas para cada perfil.

## Entrega

A demo pública deve usar dados fictícios e demonstrar a abertura de um chamado, a consulta e a mudança de status. Com a autenticação pronta, deve ser possível testar os fluxos de colaborador e técnico com contas de demonstração. Os checklists de implementação e verificação ficam nos READMEs de cada aplicação.
