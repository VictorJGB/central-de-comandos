# Backend da Central de Chamados

API REST em Java 27 e Spring Boot 4.2, com Maven e PostgreSQL. Consulte o [contexto do projeto](../CONTEXT.md) para o escopo completo.

## Implementado

- [x] Inicializar a aplicação Spring Boot com Maven Wrapper.
- [x] Separar a lógica de HTTP, serviço e acesso ao banco em controller, service e repository.
- [x] Mapear a entidade JPA para a tabela `chamados`, com ID gerado pelo banco e enum de status armazenado como texto.
- [x] Configurar a conexão com PostgreSQL e a atualização de tabelas pelo Hibernate no ambiente atual.
- [x] Listar chamados persistidos em `GET /api/chamados`. A lista vazia retorna `200` com `[]`.
- [x] Buscar um chamado em `GET /api/chamados/{id}`. ID não positivo retorna `400` e chamado inexistente retorna `404`.
- [x] Criar chamado em `POST /api/chamados`, validar o título e retornar `201` com ID e status inicial `ABERTO`.
- [x] Atualizar diretamente o status em `PATCH /api/chamados/{id}/status`, com DTO validado e persistência via `@Transactional`.
- [x] Liberar temporariamente `/api/**` no Spring Security para testar o fluxo sem login.
- [x] Adicionar Spring Boot DevTools e ocultar o campo `trace` nas respostas HTTP de erro.

## Falta para concluir

- [ ] Padronizar o formato de resposta dos chamados e dos erros. Aplicar a mesma validação de ID positivo no `GET` por ID e no `PATCH`.
- [ ] Adicionar filtro por status e paginação à listagem da fila, com ordenação definida.
- [ ] Modelar usuários, perfis de colaborador e técnico, solicitante e técnico responsável pelo chamado.
- [ ] Implementar login e controle de acesso. O colaborador consulta os próprios chamados e o técnico consulta a fila, assume chamados e altera status. Retirar a liberação temporária das rotas protegidas.
- [ ] Registrar o técnico ao assumir um chamado e tratar tentativas concorrentes de assumir o mesmo chamado.
- [ ] Registrar alterações de status no histórico, na mesma transação da atualização.
- [ ] Versionar o esquema com migrations e preparar dados fictícios para a demo.
- [ ] Revisar as propriedades versionadas e manter credenciais no ambiente.
- [ ] Corrigir o pacote do teste de inicialização para corresponder ao da aplicação. Cobrir listagem vazia, criação, validação, busca, persistência do PATCH e permissões com testes automatizados.
- [ ] Automatizar os testes no GitHub Actions e preparar o deploy do backend com PostgreSQL.

## Rodar no Windows

Com o PostgreSQL ativo em `localhost:5432`, crie o banco `central-de-chamados` e use um usuário com acesso a ele. O projeto usa a URL `jdbc:postgresql://localhost:5432/central-de-chamados`.

No PowerShell, a partir da raiz, informe as credenciais para a sessão do Maven:

```powershell
cd backend
$env:SPRING_DATASOURCE_USERNAME = Read-Host 'Usuário do PostgreSQL'
$env:SPRING_DATASOURCE_PASSWORD = Read-Host 'Senha do PostgreSQL' -MaskInput
.\mvnw.cmd spring-boot:run
```

Essas variáveis fornecem diretamente as propriedades do datasource ao Spring Boot. Se usar os placeholders `${DB_USER}` e `${DB_PASSWORD}` no `application.properties`, também pode preencher `DB_USER` e `DB_PASSWORD` na mesma sessão. Para rodar a suíte Maven, use `.\mvnw.cmd test` em `backend`.

## API atual

| Requisição | Entrada | Resultado |
| --- | --- | --- |
| `GET /api/chamados` | Nenhuma | `200` com uma lista de chamados |
| `GET /api/chamados/{id}` | ID numérico na URL | `200` com o chamado, `400` para ID inválido ou `404` se ausente |
| `POST /api/chamados` | JSON com `titulo` e `descricao` opcional | `201` com o chamado criado ou `400` para entrada inválida |
| `PATCH /api/chamados/{id}/status` | ID na URL e JSON com `status` | `200` com o chamado atualizado, `400` para status ausente ou inválido, `404` para chamado ausente |

Com HTTPie, crie um chamado e substitua `1` nos dois últimos comandos pelo ID retornado:

```powershell
http GET :8080/api/chamados
http POST :8080/api/chamados titulo="Impressora sem conexão" descricao="A impressora não aparece na rede."
http PATCH :8080/api/chamados/1/status status=RESOLVIDO
http GET :8080/api/chamados/1
```
