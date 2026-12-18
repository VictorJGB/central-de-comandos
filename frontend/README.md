# Frontend da Central de Chamados

Aplicação planejada em Next.js, TypeScript e App Router. Consulte o [contexto do projeto](../CONTEXT.md) e o [contrato atual da API](../backend/README.md).

## Preparar

- [ ] Inicializar o Next.js nesta pasta com TypeScript, App Router e ESLint. A partir de `frontend`, executar `npx create-next-app@latest .` e selecionar essas opções.
- [ ] Instalar as dependências e iniciar com `npm run dev`. Abrir `http://localhost:3000`.
- [ ] Definir o tipo `Chamado` com `id`, `titulo`, `descricao` e `status`. Aceitar descrição nula e os status `ABERTO`, `EM_ATENDIMENTO` e `RESOLVIDO`.
- [ ] Centralizar o acesso à API em um módulo TypeScript, com URL configurável e `http://localhost:8080` como endereço local.
- [ ] Implementar um modo com dados fictícios para desenvolver e testar as telas com a API desligada.

## Construir as telas

- [ ] Listar chamados usando `GET /api/chamados`. Exibir carregamento, lista vazia e erro de conexão.
- [ ] Criar formulário usando `POST /api/chamados`. Exigir título e exibir erros de validação retornados pela API.
- [ ] Criar página de detalhes usando `GET /api/chamados/{id}`. Tratar chamado inexistente.
- [ ] Adicionar atualização de status usando `PATCH /api/chamados/{id}/status`. Exibir o status devolvido pela API após salvar.
- [ ] Adicionar fila para técnicos, filtro por status e paginação quando esses recursos estiverem disponíveis no backend.
- [ ] Integrar o login e mostrar as ações de cada perfil. O colaborador acompanha os próprios chamados. O técnico assume chamados e atualiza o status.

## Verificar e publicar

- [ ] Testar abertura, consulta e atualização com dados fictícios e com a API real.
- [ ] Verificar layout em celular e desktop, rótulos dos campos, navegação por teclado e mensagens de erro.
- [ ] Configurar a URL do backend no ambiente de deploy e publicar a demo com dados fictícios.
