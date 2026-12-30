# Padrões de Branch, Commit e Pull Request

Guia rápido para manter os commits e PRs do projeto **Belatur** claros, pequenos e fáceis de revisar.

## 1. Branches

- Sempre parta da `main` atualizada (`git checkout main && git pull`).
- Use prefixos descritivos e nomes curtos em kebab-case:
  - `feat/<funcionalidade>` — nova funcionalidade (ex.: `feat/fotos`, `feat/flyway`)
  - `fix/<correcao>` — correção de bug (ex.: `fix/setup`)
  - `docs/<assunto>` — documentação (ex.: `docs/swagger`, `docs/readme`)
  - `refactor/<parte>` — refatoração sem mudança de comportamento
  - `test/<parte>` — adição ou ajuste de testes

## 2. Commits

- Faça **commits pequenos e atômicos**: um assunto lógico por commit.
- Escreva a mensagem em **português**, no **imperativo**, curta e direta (sem ponto final).
- Exemplos reais do projeto:
  - `Adiciona entidade Foto e relacionamento com Passeio`
  - `Adiciona exceção e tratamento de erro para foto não encontrada`
  - `Adiciona DTOs, service e controller de fotos`
  - `Adiciona dependências do Flyway e ativa ddl-auto=validate`
  - `Adiciona migrations iniciais de tabelas e dados de exemplo`
  - `Atualiza usuário e senha do banco no plano de estudos`

## 3. Pull Requests

### Título
- Curto e objetivo, seguindo o formato:
  - `feat: <resumo do que foi adicionado>`
  - `fix: <resumo do que foi corrigido>`
  - `docs: <resumo da documentação>`

### Descrição (template)

```markdown
## O que mudou (<PR / Sessão>)

- Resumo objetivo por área alterada (dependências, migrations, entidades, endpoints, etc.).

## Decisões técnicas (quando aplicável)

- Explique escolhas relevantes e o motivo (ex.: cascade vs 409, índices, modelagem).

## Como subir o projeto

1. Suba o PostgreSQL (`docker compose up -d` ou comando equivalente).
2. Defina a variável `DB_PASSWORD`.
3. Rode `./gradlew bootRun`.
4. Acesse o Swagger UI em `http://localhost:8080/swagger-ui.html`.

## Como testar (cenários possíveis)

1. Liste passo a passo os endpoints/testes esperados e os status HTTP (`200`, `201`, `204`, `400`, `404`).
```

### Checklist antes do merge
- [ ] `./gradlew check` (ou `./gradlew compileJava` + testes) passando sem erros.
- [ ] Endpoints testados no Swagger UI.
- [ ] Diff revisado linha por linha na aba **Files changed** no GitHub.
- [ ] Pelo menos um comentário seu de autorrevisão (dúvida, melhoria ou observação).
- [ ] Branch apagada após o merge na `main`.
