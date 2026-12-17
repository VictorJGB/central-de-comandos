# Central de Chamados

Um colaborador abre um chamado de TI e acompanha a resolução. Um técnico consulta a fila, assume o chamado e atualiza seu status.

O projeto terá duas pastas no mesmo repositório. Cada aplicação poderá ser executada separadamente.

- `backend/` — Java, Spring Boot e Maven. PostgreSQL entra depois que as primeiras rotas funcionarem.
- `frontend/` — Next.js e TypeScript. A interface usa a API por HTTP e pode usar dados fictícios durante o desenvolvimento.

## Dados de um chamado

Comece com `id`, `titulo`, `descricao` e `status`. A API gera o ID e define o estado inicial como `ABERTO`. O fluxo é `ABERTO` → `EM_ATENDIMENTO` → `RESOLVIDO`. Adicione o solicitante e o técnico responsável quando implementar o login.

## Rotas em ordem de implementação

| Método e rota | Entrada | Resposta esperada |
| --- | --- | --- |
| `GET /api/chamados` | Sem corpo | `200` com uma lista. Comece com dois chamados fictícios. |
| `POST /api/chamados` | `titulo` e `descricao` | `201` com o chamado criado em `ABERTO`. Título em branco retorna `400`. |
| `GET /api/chamados/{id}` | ID na URL | `200` com o chamado ou `404` se ele não existir. |
| `PATCH /api/chamados/{id}/status` | `status` no JSON | `200` com o chamado atualizado. Status inválido retorna `400`, ID inexistente retorna `404` e transição fora da ordem retorna `409`. |

## Exemplos para testar

Com o backend rodando em `http://localhost:8080`, teste a listagem no PowerShell.

```powershell
curl.exe -i http://localhost:8080/api/chamados
```

Para criar um chamado no Postman ou Insomnia, use `POST http://localhost:8080/api/chamados`, cabeçalho `Content-Type: application/json` e este corpo.

```json
{
  "titulo": "Impressora sem conexão",
  "descricao": "A impressora da recepção não aparece na rede."
}
```

Copie o ID retornado. Use-o no `GET /api/chamados/{id}` para conferir a criação e no `PATCH /api/chamados/{id}/status` para testar a mudança de status.

```json
{
  "status": "EM_ATENDIMENTO"
}
```

## Etapas do projeto

1. **Listagem** — retorne dois chamados fictícios e confira o JSON e o status HTTP.
2. **Fluxo em memória** — implemente criação, consulta por ID e atualização de status. Teste também título vazio, ID inexistente e tentativa de resolver um chamado ainda aberto.
3. **PostgreSQL** — crie a primeira migration e mova os dados para o banco. Reinicie a API e confira se os chamados continuam lá.
4. **Login e permissões** — o colaborador abre e consulta seus próprios chamados. O técnico vê a fila, assume um chamado e altera seu status. Ao assumir, registre o técnico responsável.
5. **Interface** — conecte primeiro a listagem e depois o formulário de abertura. Acrescente filtro por status e paginação quando o fluxo principal estiver funcionando.
