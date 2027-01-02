# Belatur

## Sobre

API REST para gerenciamento de passeios turísticos e suas respectivas galerias de fotos.

## Tecnologias

- **Java 21**
- **Spring Boot 4.1**
- **PostgreSQL**
- **Flyway**
- **springdoc (OpenAPI / Swagger UI)**

## Como rodar

### Pré-requisitos

- Java 21 instalado (`JAVA_HOME` configurado)
- Docker (para subir o banco PostgreSQL)

### 1. Subir o banco de dados com Docker

```bash
docker run --name belatur-db \
  -e POSTGRES_DB=belatur \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=sua_senha \
  -p 5432:5432 \
  -d postgres:16
```

### 2. Definir a variável `DB_PASSWORD`

```bash
export DB_PASSWORD=sua_senha
```

### 3. Executar a aplicação

```bash
./gradlew bootRun
```

O Flyway aplica as migrations automaticamente na inicialização da aplicação.

## Endpoints

Documentação interativa disponível localmente em: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

### Passeios

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/api/passeios` | Cadastra um novo passeio (`201 Created`) |
| `GET` | `/api/passeios` | Lista passeios de forma paginada, com filtro opcional `?realizados=true/false` (`200 OK`) |
| `GET` | `/api/passeios/{id}` | Busca os detalhes de um passeio com suas fotos (`200 OK` / `404 Not Found`) |
| `PUT` | `/api/passeios/{id}` | Atualiza os dados de um passeio (`200 OK` / `400` / `404`) |
| `DELETE` | `/api/passeios/{id}` | Remove um passeio (`204 No Content` / `404 Not Found`) |

### Fotos dos passeios

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/api/passeios/{passeioId}/fotos` | Adiciona uma foto ao passeio (`201 Created` / `400` / `404`) |
| `GET` | `/api/passeios/{passeioId}/fotos` | Lista todas as fotos de um passeio (`200 OK` / `404 Not Found`) |
| `GET` | `/api/passeios/{passeioId}/fotos/{fotoId}` | Busca uma foto específica do passeio (`200 OK` / `404 Not Found`) |
| `PUT` | `/api/passeios/{passeioId}/fotos/{fotoId}` | Atualiza os dados de uma foto do passeio (`200 OK` / `400` / `404`) |
| `DELETE` | `/api/passeios/{passeioId}/fotos/{fotoId}` | Remove uma foto do passeio (`204 No Content` / `404 Not Found`) |

## Decisões

- **Por que `BigDecimal`?** Valores monetários (`preco`) não devem usar `double` ou `float` por causa de erros de arredondamento de ponto flutuante binário. `BigDecimal` garante precisão exata nos cálculos e no armazenamento no banco (`NUMERIC`).
- **Por que `ProblemDetail`?** É o padrão da RFC 7807 / RFC 9457 já suportado nativamente pelo Spring. Ele padroniza as respostas de erro (`type`, `title`, `status`, `detail`) em toda a API, facilitando o consumo pelo front-end e a depuração.
- **O que acontece com as fotos ao apagar um passeio?** As fotos são vinculadas ao passeio. Ao remover um passeio, as fotos associadas também são removidas em cascata (`ON DELETE CASCADE` / `cascade = CascadeType.ALL, orphanRemoval = true`), evitando registros órfãos no banco de dados.

## Próximos passos

Roteiro dos próximos blocos do projeto:

1. **Testes automatizados** (unitários e de integração)
2. **Front-end em Angular** consumindo a API
3. **Docker** (containerização completa da aplicação + banco com `docker-compose`)
4. **Deploy na AWS**

### Por que criar testes e como fazê-los

Testes garantem que regras de negócio, validações e endpoints continuem funcionando conforme esperado quando o código evolui — reduzindo regressões e dando segurança para refatorar e abrir PRs.

Passo a passo inicial:

1. **Testes unitários dos services** (`PasseioService`, `FotoService`): use JUnit 5 + Mockito para isolar o repository e validar cenários de sucesso, erro (`404` / exceções de negócio) e mapeamento para DTOs.
2. **Testes de controller / integração**: use `@SpringBootTest` ou `@WebMvcTest` com `MockMvc` para testar rotas, status HTTP (`200`, `201`, `204`, `400`, `404`), validações de entrada (`@Valid`) e o formato de erro `ProblemDetail`.
3. **Executar tudo localmente**: rode `./gradlew test` (ou `./gradlew check`) antes de cada commit e PR para garantir que nada quebrou.
