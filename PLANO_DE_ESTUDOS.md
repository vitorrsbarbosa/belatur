# Plano de estudos: dev Java júnior

**Guia completo, sessão por sessão (versão 2)**

**Período:** 15/12/2026 a 12/3/2027

**Objetivo:** chegar pronto para vagas de desenvolvedor Java júnior, com um projeto no GitHub (a API de passeios) que serve de portfólio.

## Como usar este guia

Este guia foi feito para você seguir sozinho, sem depender de ninguém. Cada sessão tem cinco partes:

1. **Objetivo:** o que você precisa ter ao fim das 2h30.
2. **Conceitos:** a teoria que explica o que você vai fazer. Leia antes de abrir a IDE.
3. **Passo a passo:** a parte prática, na ordem.
4. **O que entregar:** o resultado concreto (um commit, um PR, uma anotação).
5. **Como conferir:** testes rápidos para saber se ficou certo.

Algumas dicas para tirar o máximo:

- **Escreva o código você mesmo.** Os trechos de código deste guia são modelos. Digite, entenda cada linha e adapte. Copiar e colar sem entender não prepara para entrevista.
- **Se travar mais de 20 minutos**, anote a dúvida, pesquise na documentação oficial (Spring, Angular, MongoDB, AWS) e siga para o próximo passo. Volte na sessão seguinte.
- **Uma sessão atrasou?** Não pule a próxima para "pagar a dívida". Faça a sessão do dia e use a sexta ou o fim de semana para recuperar, se quiser.
- **Versões mudam.** Este guia usa Java 21 e Spring Boot 4.1.x. Se algum nome de dependência ou pacote não existir na sua versão, procure na documentação oficial da versão que você está usando.
- **Sessões que já passaram** estão marcadas. Use-as para revisar e conferir se o seu projeto está igual ao descrito.

## Visão geral

| Item | Como fica |
|---|---|
| Ritmo | Segunda a sexta, das 18h às 20h30 |
| Dias fora do plano | 24, 25 e 31/12, 1/1 e os dias de Carnaval, 8 e 9/2 |
| Toda sexta | 30 minutos procurando vagas com o filtro abaixo |
| Projeto | Os blocos 1 a 6 formam um projeto só no GitHub: a API de passeios |
| Data-chave | 22/1/2027: atualizar o currículo e se candidatar à vaga da Experian |

### O que você já tem

Java, orientação a objetos, Git, SQL e banco relacional, métodos ágeis e inglês.

### Filtro de vagas

Java ou Spring Boot, júnior ou estágio, remoto, aceita graduação em andamento.

### Calendário dos blocos

| Bloco | Tema | Datas | Sessões |
|---|---|---|---|
| 1 | APIs com Spring Boot | 15/12 a 30/12 | 10 |
| 2 | Testes e depuração | 4/1 a 8/1 | 5 |
| 3 | Front-end com TypeScript e Angular | 11/1 a 21/1 | 9 |
| | Candidatura à Experian | 22/1 | 1 |
| 4 | NoSQL com MongoDB | 25/1 a 29/1 | 5 |
| 5 | Docker, CI e AWS | 1/2 a 19/2 (sem 8 e 9/2) | 13 |
| 6 | IA aplicada ao desenvolvimento | 22/2 a 5/3 | 10 |
| 7 | Revisão de código e portfólio | 8/3 a 12/3 | 5 |

### Todas as sessões

| Nº | Data | Bloco | Sessão |
|---|---|---|---|
| 1 | ter 15/12 | 1 | Fundamentos de HTTP, REST e o ambiente *(já passou)* |
| 2 | qua 16/12 | 1 | Como o Spring Boot funciona *(já passou)* |
| 3 | qui 17/12 | 1 | PR 1: setup do projeto *(já feita)* |
| 4 | sex 18/12 | 1 | PR 2: entidade Passeio, POST e lista *(já feita)* |
| 5 | seg 21/12 | 1 | PR 3: resto do CRUD, paginação e filtro |
| 6 | ter 22/12 | 1 | PR 4: validação e erros |
| 7 | qua 23/12 | 1 | PR 5: fotos |
| 8 | seg 28/12 | 1 | PR 6: Flyway e dados de exemplo |
| 9 | ter 29/12 | 1 | PR 7: Swagger completo |
| 10 | qua 30/12 | 1 | PR 8: README, revisão e tag v0.1 |
| 11 | seg 4/1 | 2 | Testes unitários com JUnit 5 |
| 12 | ter 5/1 | 2 | Mockito e testes do service |
| 13 | qua 6/1 | 2 | Testes do controller com MockMvc |
| 14 | qui 7/1 | 2 | Testes de integração com @SpringBootTest |
| 15 | sex 8/1 | 2 | Depurador e leitura de logs |
| 16 | seg 11/1 | 3 | Revisão de HTML e CSS |
| 17 | ter 12/1 | 3 | Revisão de JavaScript moderno |
| 18 | qua 13/1 | 3 | TypeScript |
| 19 | qui 14/1 | 3 | Primeiro projeto Angular e componentes |
| 20 | sex 15/1 | 3 | Templates, binding e controle de fluxo |
| 21 | seg 18/1 | 3 | Services, HttpClient e CORS: a lista de passeios |
| 22 | ter 19/1 | 3 | Rotas: a tela de detalhe com fotos |
| 23 | qua 20/1 | 3 | Formulário reativo: cadastrar passeio |
| 24 | qui 21/1 | 3 | Testes de front com Jasmine e Karma |
| 25 | sex 22/1 | | Candidatura à Experian |
| 26 | seg 25/1 | 4 | Conceitos de NoSQL |
| 27 | ter 26/1 | 4 | MongoDB na prática com mongosh |
| 28 | qua 27/1 | 4 | Modelagem de documentos e índices |
| 29 | qui 28/1 | 4 | Spring Data MongoDB na API |
| 30 | sex 29/1 | 4 | Endpoint do histórico, testes e PR |
| 31 | seg 1/2 | 5 | Docker: conceitos e primeiros comandos |
| 32 | ter 2/2 | 5 | Dockerfile da API |
| 33 | qua 3/2 | 5 | Docker Compose: API e bancos juntos |
| 34 | qui 4/2 | 5 | GitHub Actions: CI rodando os testes |
| 35 | sex 5/2 | 5 | CI: cache, badge e imagem Docker |
| 36 | qua 10/2 | 5 | AWS: conta segura, IAM e alerta de custo |
| 37 | qui 11/2 | 5 | S3: upload de fotos (parte 1) |
| 38 | sex 12/2 | 5 | S3: upload de fotos (parte 2) |
| 39 | seg 15/2 | 5 | EC2: criar o servidor |
| 40 | ter 16/2 | 5 | Publicar a API na EC2 |
| 41 | qua 17/2 | 5 | Logs, custos e a alternativa Elastic Beanstalk |
| 42 | qui 18/2 | 5 | AWS Cloud Practitioner: visão geral |
| 43 | sex 19/2 | 5 | Fechamento do bloco e PR |
| 44 | seg 22/2 | 6 | IA para entender código |
| 45 | ter 23/2 | 6 | IA para gerar testes |
| 46 | qua 24/2 | 6 | IA para refatorar |
| 47 | qui 25/2 | 6 | Como funciona um LLM e setup do Spring AI |
| 48 | sex 26/2 | 6 | Primeiro endpoint com Spring AI |
| 49 | seg 1/3 | 6 | Saída estruturada: gerar descrição de passeio |
| 50 | ter 2/3 | 6 | Testes, erros e custos da função de IA |
| 51 | qua 3/3 | 6 | Noções de RAG |
| 52 | qui 4/3 | 6 | Noções de agentes e tool calling |
| 53 | sex 5/3 | 6 | Fechamento do bloco e PR |
| 54 | seg 8/3 | 7 | Revisão de PRs open source (parte 1) |
| 55 | ter 9/3 | 7 | Revisão de PRs open source (parte 2) |
| 56 | qua 10/3 | 7 | README final do projeto |
| 57 | qui 11/3 | 7 | Currículo e LinkedIn |
| 58 | sex 12/3 | 7 | Rodada de candidaturas |

## A rotina de cada sessão de código

Quase toda sessão de código segue o mesmo fluxo de Git. Aprenda uma vez e repita:

1. Atualize a `main`: `git checkout main` e `git pull`.
2. Crie uma branch com nome descritivo: `git checkout -b feat/nome-da-parte`.
3. Trabalhe em commits pequenos, cada um com uma mensagem clara no imperativo, por exemplo `Adiciona validação no PasseioRequest`.
4. Rode a aplicação e os testes antes de abrir o PR: `./gradlew check`.
5. Faça `git push -u origin feat/nome-da-parte` e abra o pull request no GitHub.
6. Na descrição do PR, escreva: **o que mudou**, **por que** e **como testar**.
7. Antes do merge, leia o diff linha por linha na aba "Files changed", como se fosse o código de outra pessoa. Deixe pelo menos um comentário seu (uma dúvida, um ponto a melhorar). Isso treina revisão de código.
8. Faça o merge e apague a branch.

## A rotina de sexta: 30 minutos de vagas

Toda sexta, reserve os últimos 30 minutos da sessão para procurar vagas:

1. Busque nos sites que você já usa (LinkedIn, Gupy, Indeed, Programathor, newsletters) com o filtro: **Java ou Spring Boot, júnior ou estágio, remoto, aceita graduação em andamento**.
2. Abra a página da vaga e confira se ela ainda está aberta e o que pede.
3. Anote numa planilha: empresa, cargo, link, o que pede, data e status (vista, candidatado, resposta).
4. Marque o que a vaga pede e você ainda não tem. Isso mostra onde focar.
5. Se a vaga combina, candidate-se no mesmo dia.

---
# Bloco 1: APIs com Spring Boot (15/12 a 30/12)

**Meta do bloco:** criar uma API REST com Spring Boot e PostgreSQL, com CRUD, validação, tratamento de erros e documentação Swagger (OpenAPI). Abrir um pull request para cada parte, para treinar revisão de código.

**Sessões:** 15, 16, 17, 18, 21, 22, 23, 28, 29 e 30/12.

## O projeto: API de passeios de uma agência de turismo

Um sistema para listar passeios anteriores, abrir um passeio e ver as fotos e as informações dele.

**Entidades**

- **Passeio:** título, descrição, destino, data e preço.
- **Foto:** endereço da imagem (URL), legenda e ordem, ligada a um passeio (`@ManyToOne`).

Por enquanto a foto é só um link. O upload de verdade entra no bloco 5, com a AWS (S3).

**Endpoints**

```
GET    /api/passeios?realizados=true    lista paginada dos passeios anteriores
GET    /api/passeios/{id}               detalhes do passeio, com as fotos
POST   /api/passeios
PUT    /api/passeios/{id}
DELETE /api/passeios/{id}
GET    /api/passeios/{id}/fotos
POST   /api/passeios/{id}/fotos
DELETE /api/passeios/{id}/fotos/{fotoId}
```

**Um pull request por sessão**

| PR | Data | Parte | O que entra |
|---|---|---|---|
| 1 | 17/12 | Setup | Projeto, PostgreSQL, Swagger abrindo e um `GET /api/ping` |
| 2 | 18/12 | Passeio | Entidade, repository, POST e a lista, com DTOs em `record` |
| 3 | 21/12 | Resto do CRUD | GET por id, PUT, DELETE, status 201, 204 e 404, paginação e o filtro de realizados |
| 4 | 22/12 | Validação e erros | `@Valid` nos DTOs e um `@RestControllerAdvice` que devolve `ProblemDetail` |
| 5 | 23/12 | Fotos | Foto com `@ManyToOne`, os endpoints de fotos e o detalhe do passeio com as fotos |
| 6 | 28/12 | Flyway | Migrations no lugar do `ddl-auto` e alguns passeios de exemplo |
| 7 | 29/12 | Swagger completo | `@Tag`, `@Operation` e exemplos de pedido e de erro |
| 8 | 30/12 | Fechamento | README explicando como rodar, uma releitura dos PRs e a tag `v0.1` |

**Estrutura de pacotes sugerida**

```
src/main/java/.../passeios
├── PasseiosApplication.java
├── passeio
│   ├── Passeio.java              (entidade)
│   ├── PasseioRepository.java
│   ├── PasseioService.java
│   ├── PasseioController.java
│   └── dto/ (PasseioRequest, PasseioResponse, PasseioDetalheResponse)
├── foto
│   ├── Foto.java, FotoRepository.java, FotoController.java
│   └── dto/ (FotoRequest, FotoResponse)
└── erro
    ├── PasseioNaoEncontradoException.java
    └── TratadorDeErros.java      (@RestControllerAdvice)
```

Organizar por funcionalidade (passeio, foto) e não por tipo (controllers, services) deixa cada parte do sistema num lugar só. As duas formas são aceitas no mercado; escolha uma e mantenha.

---

## Sessão 1 · ter 15/12 · Fundamentos de HTTP, REST e o ambiente

**Status:** já passou. O roteiro detalhado da API começou em 17/12, então use esta sessão para revisar a base. Se algum item abaixo ainda não estiver claro ou instalado, faça antes da próxima sessão de código.

**Objetivo:** entender o que é uma API REST e ter o ambiente pronto.

**Conceitos**

- **HTTP** é o protocolo que o navegador e os sistemas usam para conversar. Toda conversa é um **pedido** (request) e uma **resposta** (response).
- Um pedido tem **método** (o que fazer), **URL** (onde), **cabeçalhos** (informações extras, como `Content-Type: application/json`) e, às vezes, um **corpo** (os dados).
- Os métodos principais e o que significam numa API REST:
  - `GET`: buscar dados. Não muda nada no servidor.
  - `POST`: criar um recurso novo.
  - `PUT`: substituir um recurso que já existe.
  - `PATCH`: alterar só parte de um recurso.
  - `DELETE`: apagar.
- **Códigos de status** dizem como foi o pedido:
  - `200 OK` (deu certo), `201 Created` (criado), `204 No Content` (deu certo e não há corpo, comum no DELETE).
  - `400 Bad Request` (dados errados), `404 Not Found` (não existe), `409 Conflict` (conflito com o estado atual).
  - `500 Internal Server Error` (erro no servidor; numa API bem feita, quase nunca deve aparecer).
- **REST** é um estilo de desenhar APIs: tudo é um **recurso** com um endereço (`/api/passeios/7`), e o método HTTP diz a ação. Por isso a URL usa substantivos (`/passeios`) e não verbos (`/criarPasseio`).
- **JSON** é o formato dos dados: `{"titulo": "Praia do Gunga", "preco": 120.00}`.

**Passo a passo**

1. Instale o **JDK 21** (por exemplo, Eclipse Temurin) e confira com `java -version`.
2. Instale uma IDE: IntelliJ IDEA Community ou VS Code com o pacote de extensões Java.
3. Confira o Git: `git --version`, e configure nome e e-mail com `git config --global`.
4. Instale o **Docker Desktop** (vai servir para o PostgreSQL agora e para o bloco 5).
5. Instale o **Postman** (ou use o Insomnia) para testar a API.
6. No Postman, faça um `GET` em uma API pública de teste (por exemplo, `https://jsonplaceholder.typicode.com/posts/1`) e observe: o status, os cabeçalhos e o corpo JSON.
7. Faça um `POST` na mesma API, com um corpo JSON, e veja o `201`.

**O que entregar:** ambiente instalado e uma anotação sua, em poucas linhas, explicando a diferença entre PUT e PATCH e entre 400 e 404.

**Como conferir**

- `java -version` mostra 21.
- `docker run hello-world` funciona.
- Você consegue explicar, sem olhar, o que é um recurso REST e para que serve cada método.

---

## Sessão 2 · qua 16/12 · Como o Spring Boot funciona

**Status:** já passou. Use para revisar os conceitos que sustentam todo o bloco.

**Objetivo:** entender as peças do Spring Boot antes de escrever o projeto.

**Conceitos**

- **Spring** é um framework que cria e liga os objetos da sua aplicação por você. Isso se chama **inversão de controle (IoC)**: em vez de você dar `new` em tudo, o Spring cria os objetos (chamados **beans**) e entrega para quem precisa.
- **Injeção de dependência (DI):** uma classe declara no construtor o que precisa, e o Spring entrega. Exemplo: o `PasseioService` pede um `PasseioRepository` no construtor. Prefira sempre injeção pelo construtor (e não `@Autowired` em atributo), porque facilita os testes.
- **Spring Boot** é o Spring com configuração automática: ele olha as dependências do projeto e configura o resto (servidor web embutido, conexão com o banco etc.).
- **Starters** são pacotes de dependências prontos, como o de Web e o de Data JPA.
- **As três camadas de uma API:**
  - **Controller** (`@RestController`): recebe o pedido HTTP e devolve a resposta. Não tem regra de negócio.
  - **Service** (`@Service`): tem as regras de negócio.
  - **Repository** (`interface ... extends JpaRepository`): fala com o banco.
- **JPA e Hibernate:** JPA é a especificação de como mapear classes Java para tabelas; Hibernate é a implementação que o Spring usa. Uma classe com `@Entity` vira uma tabela.
- **DTO** (Data Transfer Object): o objeto que entra e sai pela API. Separar o DTO da entidade evita expor o banco e permite mudar um sem quebrar o outro. Em Java 21, DTOs ficam ótimos como `record`.
- **`application.properties`:** o arquivo de configuração (porta, banco, logs).

**Passo a passo**

1. Leia a página "Spring Boot Reference: Getting Started" na documentação oficial.
2. Desenhe no papel o caminho de um `POST /api/passeios`: Postman → Controller → Service → Repository → banco, e a volta.
3. Escreva, sem IDE, como seria a assinatura de um método de controller que recebe um passeio e devolve 201.

**O que entregar:** o desenho do fluxo e uma anotação explicando IoC e DI com suas palavras.

**Como conferir:** você consegue responder: "por que o controller não deve acessar o repository direto?" (Resposta: a regra de negócio fica no service, num só lugar, e fica mais fácil testar e reaproveitar.)

---

## Sessão 3 · qui 17/12 · PR 1: setup do projeto

**Status:** sessão já feita. Confira se o seu projeto está como descrito abaixo; se faltar algo, complete antes da sessão 5.

**Objetivo:** ter o projeto rodando, ligado ao PostgreSQL, com o Swagger abrindo e um endpoint de teste.

**Conceitos**

- **Spring Initializr** (start.spring.io) gera o esqueleto do projeto com as dependências escolhidas.
- **Gradle** é a ferramenta de build: baixa dependências (listadas no `build.gradle`), compila, testa e empacota. O `gradlew` (Gradle Wrapper) garante que todo mundo use a mesma versão do Gradle.
- **Dependências escolhidas e para que servem:**
  - **Spring Web:** controllers REST e o servidor embutido.
  - **Spring Data JPA:** repositórios e o Hibernate.
  - **PostgreSQL Driver:** a conexão com o banco.
  - **Validation:** as anotações `@NotBlank`, `@Positive` etc. (usadas no PR 4).
  - **DevTools:** reinicia a aplicação sozinho quando você salva.
- **`ddl-auto=update`:** o Hibernate cria e altera as tabelas a partir das entidades. É prático no começo, mas arriscado em produção. No PR 6 ele será trocado pelo Flyway.
- **Variável de ambiente para a senha:** senha nunca vai para o Git. No `application.properties` você escreve `${DB_PASSWORD}` e o valor vem do sistema.
- **OpenAPI e Swagger:** OpenAPI é um padrão para descrever uma API; o Swagger UI é a página que mostra essa descrição e deixa você testar os endpoints no navegador. A biblioteca **springdoc** gera tudo a partir do seu código.

**Passo a passo**

1. Crie o repositório no GitHub com README e `.gitignore` de Java, e depois uma branch `feat/setup`.
2. No Spring Initializr, escolha Gradle - Groovy, Java 21 e Spring Boot 4.x, com Spring Web, Spring Data JPA, PostgreSQL Driver, Validation e DevTools.
3. Suba o PostgreSQL, instalado ou no Docker, e crie um banco chamado `passeios`. Com Docker:
   ```
   docker run --name passeios-db -e POSTGRES_DB=passeios -e POSTGRES_USER=passeios -e POSTGRES_PASSWORD=troque-esta-senha -p 5432:5432 -d postgres:17
   ```
4. No `application.properties`, configure a conexão com o banco, deixe a senha numa variável de ambiente e use `ddl-auto=update` por enquanto:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/passeios
   spring.datasource.username=passeios
   spring.datasource.password=${DB_PASSWORD}
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```
5. Adicione o `springdoc-openapi-starter-webmvc-ui` na versão 3.x no `build.gradle` e veja se o `/swagger-ui.html` abre.
6. Crie um controller com `GET /api/ping` e teste pelo Swagger:
   ```java
   @RestController
   @RequestMapping("/api")
   public class PingController {
       @GetMapping("/ping")
       public Map<String, String> ping() {
           return Map.of("status", "ok");
       }
   }
   ```
7. Abra o PR dizendo o que mudou e como testar, e leia o diff linha por linha antes do merge.

A sugestão é usar o Spring Boot 4.1 e não o 4.2, porque não deu para confirmar que o springdoc 3 já funciona com a 4.2.

**O que entregar:** PR 1 mesclado na `main`.

**Como conferir**

- `./gradlew bootRun` sobe sem erro (com a variável `DB_PASSWORD` definida).
- `http://localhost:8080/swagger-ui.html` abre e mostra o `GET /api/ping`.
- O `GET /api/ping` devolve `{"status":"ok"}` com status 200.
- Nenhuma senha aparece no repositório (`git log -p | grep -i senha` não acha nada).

---

## Sessão 4 · sex 18/12 · PR 2: entidade Passeio, POST e lista

**Status:** sessão já feita. Confira se o seu projeto está como descrito abaixo. O PR 3 parte deste, então ele precisa estar mesclado.

**Objetivo:** cadastrar passeios e listar os passeios cadastrados.

**Conceitos**

- **Entidade JPA:** uma classe com `@Entity` vira tabela. `@Id` marca a chave primária e `@GeneratedValue(strategy = GenerationType.IDENTITY)` deixa o banco gerar o número.
- **Tipos certos para cada campo:**
  - `LocalDate` para a data do passeio (só dia, sem hora).
  - `BigDecimal` para o preço. Nunca use `double` para dinheiro: `0.1 + 0.2` em `double` não dá `0.3` exato.
- **JPA exige um construtor sem argumentos** na entidade; deixe-o `protected` para ninguém usar por engano.
- **`JpaRepository<Passeio, Long>`** já traz `save`, `findById`, `findAll`, `deleteById` e outros, sem você escrever SQL.
- **`record`** é uma classe imutável e curta, ideal para DTO: `public record PasseioResponse(Long id, String titulo) {}` já tem construtor, getters (`titulo()`), `equals`, `hashCode` e `toString`.
- **`ResponseEntity`** permite controlar o status e os cabeçalhos da resposta. No POST, o certo é devolver `201 Created` com o cabeçalho `Location` apontando para o recurso novo.

**Passo a passo**

1. Crie a branch `feat/passeio` a partir da `main` atualizada.
2. Crie a entidade:
   ```java
   @Entity
   @Table(name = "passeio")
   public class Passeio {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       private Long id;

       @Column(nullable = false)
       private String titulo;

       @Column(length = 2000)
       private String descricao;

       @Column(nullable = false)
       private String destino;

       @Column(nullable = false)
       private LocalDate data;

       @Column(nullable = false, precision = 10, scale = 2)
       private BigDecimal preco;

       protected Passeio() {}

       public Passeio(String titulo, String descricao, String destino,
                      LocalDate data, BigDecimal preco) {
           this.titulo = titulo;
           this.descricao = descricao;
           this.destino = destino;
           this.data = data;
           this.preco = preco;
       }

       // getters, e um método atualizar(...) que será usado no PUT
   }
   ```
3. Crie o repository: `public interface PasseioRepository extends JpaRepository<Passeio, Long> {}`.
4. Crie os DTOs como `record`:
   ```java
   public record PasseioRequest(String titulo, String descricao, String destino,
                                LocalDate data, BigDecimal preco) {}

   public record PasseioResponse(Long id, String titulo, String descricao,
                                 String destino, LocalDate data, BigDecimal preco) {
       public static PasseioResponse de(Passeio p) {
           return new PasseioResponse(p.getId(), p.getTitulo(), p.getDescricao(),
                   p.getDestino(), p.getData(), p.getPreco());
       }
   }
   ```
5. Crie o service com dois métodos, `criar(PasseioRequest)` e `listar()`, que convertem entre DTO e entidade.
6. Crie o controller:
   ```java
   @RestController
   @RequestMapping("/api/passeios")
   public class PasseioController {
       private final PasseioService service;

       public PasseioController(PasseioService service) {
           this.service = service;
       }

       @PostMapping
       public ResponseEntity<PasseioResponse> criar(@RequestBody PasseioRequest req,
                                                    UriComponentsBuilder uri) {
           PasseioResponse criado = service.criar(req);
           URI local = uri.path("/api/passeios/{id}").buildAndExpand(criado.id()).toUri();
           return ResponseEntity.created(local).body(criado);
       }

       @GetMapping
       public List<PasseioResponse> listar() {
           return service.listar();
       }
   }
   ```
7. Teste pelo Swagger: crie 3 passeios (2 com data no passado e 1 no futuro, o que vai servir no filtro do PR 3) e liste.
8. Abra o PR e leia o diff antes do merge.

**O que entregar:** PR 2 mesclado na `main`.

**Como conferir**

- O POST devolve **201**, o corpo com o `id` gerado e o cabeçalho `Location`.
- O GET devolve a lista com os passeios criados.
- No banco (`docker exec -it passeios-db psql -U passeios -d passeios` e depois `\d passeio`), a tabela existe com as colunas certas e `preco` é `numeric(10,2)`.
- A entidade não aparece direto na resposta: o controller devolve só DTOs.

---
## Sessão 5 · seg 21/12 · PR 3: resto do CRUD, paginação e filtro

**Objetivo:** completar o CRUD do passeio (buscar por id, editar, apagar), com os status HTTP certos, a lista paginada e o filtro de passeios realizados.

**Conceitos**

- **CRUD** = Create, Read, Update, Delete. Depois desta sessão, o passeio tem os quatro.
- **`Optional`:** `findById` devolve um `Optional<Passeio>`, porque o id pode não existir. Use `orElseThrow(...)` para transformar "não achou" em erro 404.
- **`ResponseStatusException`:** uma forma rápida de devolver um status de erro. Nesta sessão, use para o 404; no PR 4 ela será trocada por uma exceção sua, tratada num lugar central.
- **`@Transactional` e dirty checking:** dentro de uma transação, o Hibernate percebe sozinho que você mudou os campos de uma entidade carregada do banco e faz o `UPDATE` no fim. Por isso, no PUT, basta carregar o passeio, mudar os campos e sair do método.
- **Paginação:** uma lista sem limite pode devolver milhares de linhas. O Spring Data entende os parâmetros `?page=0&size=10&sort=data,desc` e entrega um `Pageable` ao controller. O repository devolve um `Page`, que tem os itens e o total.
- **Consultas derivadas do nome do método:** o Spring Data cria a consulta a partir do nome. `findByDataBefore(LocalDate data, Pageable p)` vira `WHERE data < ?` com paginação.
- **Status de cada operação:** `GET` por id → 200 ou 404; `PUT` → 200 ou 404; `DELETE` → 204 ou 404.

**Passo a passo**

1. Crie a branch `feat/crud-passeio` a partir da `main` atualizada (com o PR 2 mesclado).
2. No repository, adicione as consultas do filtro:
   ```java
   Page<Passeio> findByDataBefore(LocalDate data, Pageable pageable);
   Page<Passeio> findByDataGreaterThanEqual(LocalDate data, Pageable pageable);
   ```
3. No service, crie `buscar(Long id)`:
   ```java
   public PasseioResponse buscar(Long id) {
       Passeio p = repository.findById(id)
           .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Passeio " + id + " não encontrado"));
       return PasseioResponse.de(p);
   }
   ```
4. Crie `atualizar(Long id, PasseioRequest req)` com `@Transactional`: carregue o passeio, chame um método `atualizar(...)` da entidade com os campos novos e devolva o DTO.
5. Crie `apagar(Long id)`: se `!repository.existsById(id)`, lance o 404; senão, `deleteById(id)`.
6. Troque o `listar()` por uma versão paginada com filtro:
   ```java
   public Page<PasseioResponse> listar(Boolean realizados, Pageable pageable) {
       LocalDate hoje = LocalDate.now();
       Page<Passeio> pagina;
       if (Boolean.TRUE.equals(realizados)) {
           pagina = repository.findByDataBefore(hoje, pageable);
       } else if (Boolean.FALSE.equals(realizados)) {
           pagina = repository.findByDataGreaterThanEqual(hoje, pageable);
       } else {
           pagina = repository.findAll(pageable);
       }
       return pagina.map(PasseioResponse::de);
   }
   ```
7. No controller, adicione os endpoints:
   ```java
   @GetMapping
   public PagedModel<PasseioResponse> listar(
           @RequestParam(required = false) Boolean realizados,
           @PageableDefault(size = 10, sort = "data", direction = Sort.Direction.DESC) Pageable pageable) {
       return new PagedModel<>(service.listar(realizados, pageable));
   }

   @GetMapping("/{id}")
   public PasseioResponse buscar(@PathVariable Long id) { return service.buscar(id); }

   @PutMapping("/{id}")
   public PasseioResponse atualizar(@PathVariable Long id, @RequestBody PasseioRequest req) {
       return service.atualizar(id, req);
   }

   @DeleteMapping("/{id}")
   public ResponseEntity<Void> apagar(@PathVariable Long id) {
       service.apagar(id);
       return ResponseEntity.noContent().build();
   }
   ```
   O `PagedModel` (do Spring Data) devolve um JSON estável com `content` e `page`. Devolver o `Page` direto funciona, mas o Spring avisa que o formato dele pode mudar.
8. Teste tudo pelo Swagger (lista da próxima seção).
9. Abra o PR, liste no texto os testes que você fez e leia o diff antes do merge.

**O que entregar:** PR 3 mesclado.

**Como conferir**

- `GET /api/passeios?realizados=true` traz só os passeios com data passada, do mais recente para o mais antigo.
- `GET /api/passeios?page=0&size=1` traz um item e mostra o total de elementos e de páginas.
- `GET /api/passeios/999` devolve 404.
- `PUT` muda o passeio e um `GET` depois mostra a mudança.
- `DELETE` devolve 204, e um segundo `DELETE` no mesmo id devolve 404.

---

## Sessão 6 · ter 22/12 · PR 4: validação e erros

**Objetivo:** fazer a API recusar dados ruins com uma resposta clara, sempre no mesmo formato.

**Conceitos**

- **Bean Validation** é a especificação de validação por anotações. As mais usadas:
  - `@NotBlank`: texto não pode ser nulo, vazio ou só espaços.
  - `@NotNull`: o valor não pode ser nulo (para datas, números).
  - `@Size(max = 2000)`: limita o tamanho de um texto.
  - `@Positive`: número maior que zero.
- **`@Valid`** no parâmetro do controller manda o Spring validar o corpo antes de chamar o método. Se falhar, ele lança `MethodArgumentNotValidException`.
- **`@RestControllerAdvice`** é uma classe que "escuta" exceções de todos os controllers. Cada método com `@ExceptionHandler(TipoDaExcecao.class)` decide a resposta para aquele tipo de erro. Assim o tratamento de erro fica num lugar só, e não espalhado em `try/catch`.
- **`ProblemDetail`** (padrão RFC 9457) é um formato JSON padronizado para erros, com `type`, `title`, `status`, `detail` e `instance`, e você pode acrescentar campos. Usar um formato padrão facilita para quem consome a API, como o front em Angular no bloco 3.
- **Exceção de domínio:** criar a sua própria exceção (`PasseioNaoEncontradoException`) deixa o service falar a língua do negócio, sem depender de classes HTTP.

**Passo a passo**

1. Crie a branch `feat/validacao` a partir da `main` atualizada.
2. Nos DTOs de entrada do Passeio, ponha as anotações do Bean Validation: `@NotBlank` em título e destino, `@Size` na descrição, `@NotNull` e `@Positive` no preço, `@NotNull` na data:
   ```java
   public record PasseioRequest(
       @NotBlank @Size(max = 150) String titulo,
       @Size(max = 2000) String descricao,
       @NotBlank String destino,
       @NotNull LocalDate data,
       @NotNull @Positive BigDecimal preco) {}
   ```
3. Marque o corpo do POST e do PUT com `@Valid` no controller: `@Valid @RequestBody PasseioRequest req`.
4. Crie uma exceção sua, como `PasseioNaoEncontradoException`, e lance ela no service quando o id não existir (no lugar da `ResponseStatusException` do PR 3):
   ```java
   public class PasseioNaoEncontradoException extends RuntimeException {
       public PasseioNaoEncontradoException(Long id) {
           super("Passeio " + id + " não encontrado");
       }
   }
   ```
5. Crie uma classe com `@RestControllerAdvice` e um `@ExceptionHandler` para cada caso: validação (`MethodArgumentNotValidException`, 400) e não encontrado (404).
6. Faça cada handler devolver um `ProblemDetail`, com título, detalhe e, na validação, a lista de campos com erro:
   ```java
   @RestControllerAdvice
   public class TratadorDeErros {

       @ExceptionHandler(PasseioNaoEncontradoException.class)
       public ProblemDetail naoEncontrado(PasseioNaoEncontradoException e) {
           ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
           pd.setTitle("Recurso não encontrado");
           return pd;
       }

       @ExceptionHandler(MethodArgumentNotValidException.class)
       public ProblemDetail validacao(MethodArgumentNotValidException e) {
           ProblemDetail pd = ProblemDetail.forStatusAndDetail(
               HttpStatus.BAD_REQUEST, "Um ou mais campos estão inválidos");
           pd.setTitle("Dados inválidos");
           Map<String, String> campos = new LinkedHashMap<>();
           e.getBindingResult().getFieldErrors()
               .forEach(f -> campos.put(f.getField(), f.getDefaultMessage()));
           pd.setProperty("campos", campos);
           return pd;
       }
   }
   ```
7. Teste pelo Swagger: um POST sem título, um preço negativo e um GET com id que não existe.
8. Abra o PR com o que mudou e os 3 testes que você fez, e leia o diff antes do merge.

**Para pesquisar se travar:** `spring.mvc.problemdetails.enabled` e a diferença entre 400 e 422.

**O que entregar:** PR 4 mesclado.

**Como conferir**

- Um POST inválido volta **400** com `ProblemDetail` e a lista `campos` dizendo o que está errado.
- Um id inexistente volta **404** no mesmo formato.
- Um POST válido continua devolvendo 201.

---

## Sessão 7 · qua 23/12 · PR 5: fotos

**Objetivo:** abrir um passeio e ver as fotos dele. Por enquanto a foto é só um link; o upload de verdade entra no bloco 5, com o S3.

**Conceitos**

- **Relacionamentos JPA:**
  - `@ManyToOne` na Foto: muitas fotos pertencem a um passeio. No banco, vira uma coluna `passeio_id` na tabela `foto`, com chave estrangeira.
  - `@OneToMany(mappedBy = "passeio")` no Passeio: o outro lado da mesma relação. O `mappedBy` diz que quem manda na coluna é a Foto.
- **`FetchType.LAZY`:** a relação só é carregada do banco quando você acessa. Em `@ManyToOne`, o padrão é EAGER (carrega sempre); deixe `LAZY` para não fazer consultas à toa.
- **Problema N+1:** ao listar 10 passeios e acessar as fotos de cada um, o Hibernate pode fazer 1 consulta para a lista e mais 10 para as fotos. Para o detalhe de um passeio isso não pesa; para listas, use uma consulta com `JOIN FETCH` ou busque as fotos de uma vez.
- **Cascade:** define o que acontece com as fotos quando algo acontece com o passeio (veja a decisão abaixo).
- **Recurso aninhado:** `/api/passeios/{id}/fotos` deixa claro na URL que a foto pertence a um passeio.

**Passo a passo**

1. Crie a branch `feat/fotos`.
2. Crie a entidade Foto com url, legenda e ordem, e o `@ManyToOne` para Passeio:
   ```java
   @Entity
   @Table(name = "foto")
   public class Foto {
       @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
       private Long id;

       @Column(nullable = false, length = 1000)
       private String url;

       private String legenda;

       @Column(nullable = false)
       private Integer ordem;

       @ManyToOne(fetch = FetchType.LAZY, optional = false)
       @JoinColumn(name = "passeio_id")
       private Passeio passeio;

       protected Foto() {}
       // construtor e getters
   }
   ```
3. Decida o que acontece com as fotos quando um passeio é apagado (veja a tabela abaixo) e configure isso no lado do Passeio.
4. Crie o repository de Foto, com uma busca por passeio ordenada pela ordem: `List<Foto> findByPasseioIdOrderByOrdemAsc(Long passeioId);`
5. Faça os 3 endpoints: `GET` e `POST /api/passeios/{id}/fotos` e `DELETE /api/passeios/{id}/fotos/{fotoId}`, com DTOs em `record` (`FotoRequest(url, legenda, ordem)` e `FotoResponse(id, url, legenda, ordem)`).
6. Mude o `GET /api/passeios/{id}` para devolver o passeio com a lista de fotos, num DTO de detalhe:
   ```java
   public record PasseioDetalheResponse(Long id, String titulo, String descricao,
       String destino, LocalDate data, BigDecimal preco, List<FotoResponse> fotos) {}
   ```
7. Reaproveite a validação do PR 4: url obrigatória (`@NotBlank`) e 404 quando o passeio ou a foto não existem. No DELETE da foto, confira também se a foto é mesmo daquele passeio; se não for, devolva 404.
8. Teste no Swagger: cadastre 2 fotos num passeio, abra o detalhe e apague uma.
9. Abra o PR e leia o diff antes do merge.

### A decisão sobre apagar um passeio

Esta escolha ainda é sua. As duas opções:

| Opção | O que acontece | Como fica no código |
|---|---|---|
| Apagar junto | As fotos somem com o passeio | `@OneToMany(mappedBy = "passeio", cascade = CascadeType.ALL, orphanRemoval = true)` |
| Bloquear | O DELETE volta 409 enquanto o passeio tiver fotos | Checar no service e lançar uma exceção tratada no advice |

Para um catálogo de passeios, apagar junto é o mais comum, porque uma foto não faz sentido sem o passeio. Escreva no texto do PR qual você escolheu e por quê: isso é exatamente o tipo de decisão que um revisor quer ver explicada.

**Para pesquisar se travar:** `FetchType.LAZY` e o problema de N+1 ao carregar as fotos.

**O que entregar:** PR 5 mesclado.

**Como conferir**

- O detalhe do passeio traz as fotos em ordem, e os 3 endpoints de fotos funcionam no Swagger.
- `POST` de foto em passeio inexistente devolve 404.
- Apagar um passeio com fotos faz o que você decidiu (apaga junto ou devolve 409).

---

## Sessão 8 · seg 28/12 · PR 6: Flyway e dados de exemplo

**Objetivo:** trocar a criação automática de tabelas por migrations versionadas e ter passeios de exemplo ao subir o banco.

**Conceitos**

- **Por que sair do `ddl-auto=update`:** ele altera o banco sem registro e não sabe apagar colunas nem migrar dados. Em equipe e em produção, cada mudança no banco precisa ser um arquivo versionado, revisado em PR como qualquer código.
- **Flyway** roda scripts SQL numerados, na ordem, e guarda na tabela `flyway_schema_history` quais já rodaram. Cada script roda uma vez só.
- **Nome dos arquivos:** `V1__cria_tabelas.sql`, `V2__dados_exemplo.sql` (letra V, número, **dois** sublinhados, descrição). Ficam em `src/main/resources/db/migration`.
- **Regra de ouro:** nunca edite uma migration que já rodou. Para mudar algo, crie a próxima (`V3__...`).
- **`ddl-auto=validate`:** o Hibernate passa a só conferir se as entidades batem com as tabelas, sem mudar nada. Se não bater, a aplicação não sobe, o que avisa cedo de um erro.

**Passo a passo**

1. Crie a branch `feat/flyway`.
2. Adicione as dependências do Flyway. No Spring Boot 4, use o starter do Flyway (`spring-boot-starter-flyway`) e o módulo do PostgreSQL (`flyway-database-postgresql`). No Initializr, a opção se chama "Flyway Migration".
3. Gere o SQL atual como ponto de partida: olhe as tabelas no `psql` (`\d passeio`, `\d foto`) e escreva o `V1__cria_tabelas.sql`:
   ```sql
   CREATE TABLE passeio (
       id         BIGSERIAL PRIMARY KEY,
       titulo     VARCHAR(150)   NOT NULL,
       descricao  VARCHAR(2000),
       destino    VARCHAR(255)   NOT NULL,
       data       DATE           NOT NULL,
       preco      NUMERIC(10, 2) NOT NULL
   );

   CREATE TABLE foto (
       id          BIGSERIAL PRIMARY KEY,
       url         VARCHAR(1000) NOT NULL,
       legenda     VARCHAR(255),
       ordem       INTEGER       NOT NULL,
       passeio_id  BIGINT        NOT NULL REFERENCES passeio (id)
   );

   CREATE INDEX idx_foto_passeio ON foto (passeio_id);
   ```
   Ajuste tamanhos e nomes para baterem exatamente com as suas entidades.
4. Escreva o `V2__dados_exemplo.sql` com 5 ou 6 passeios (alguns no passado, alguns no futuro) e 2 ou 3 fotos em cada passeio passado, com URLs de imagens públicas de exemplo.
5. No `application.properties`, troque para `spring.jpa.hibernate.ddl-auto=validate`.
6. Apague o banco de desenvolvimento e recrie do zero, para o Flyway começar limpo: `docker rm -f passeios-db` e rode de novo o `docker run` da sessão 3.
7. Suba a aplicação e veja no log as linhas do Flyway aplicando V1 e V2.
8. Abra o PR e leia o diff antes do merge.

**Para pesquisar se travar:** `spring.flyway.baseline-on-migrate` (para bancos que já existiam antes do Flyway).

**O que entregar:** PR 6 mesclado.

**Como conferir**

- No `psql`, `SELECT * FROM flyway_schema_history;` mostra V1 e V2 com `success = true`.
- `GET /api/passeios?realizados=true` já traz os passeios de exemplo, sem você cadastrar nada.
- A aplicação sobe com `ddl-auto=validate` sem erro.

---

## Sessão 9 · ter 29/12 · PR 7: Swagger completo

**Objetivo:** deixar a documentação da API clara para quem nunca viu o projeto, com descrições, exemplos de pedido e de erro.

**Conceitos**

- **Documentação viva:** o springdoc lê o seu código e as anotações para gerar o OpenAPI. Se o código mudar, a documentação muda junto.
- **Anotações principais:**
  - `@Tag(name = "Passeios", description = "...")` na classe: agrupa os endpoints.
  - `@Operation(summary = "...", description = "...")` no método: explica o endpoint.
  - `@ApiResponse(responseCode = "404", description = "...")`: documenta cada resposta possível.
  - `@Schema(description = "...", example = "...")` nos campos dos DTOs: mostra exemplos no Swagger.
  - `@Parameter(description = "...")` em parâmetros como `realizados`.
- **Informações gerais da API:** um bean `OpenAPI` com título, versão e descrição aparece no topo do Swagger.

**Passo a passo**

1. Crie a branch `docs/swagger`.
2. Crie uma classe de configuração com um `@Bean` que devolve `new OpenAPI().info(new Info().title("API de Passeios").version("0.1").description("..."))`.
3. Ponha `@Tag` nos controllers de passeio e de foto.
4. Ponha `@Operation` em cada endpoint, com um resumo curto e uma descrição do comportamento (por exemplo, como funciona o filtro `realizados`).
5. Documente as respostas de erro com `@ApiResponse`: 400 no POST e no PUT, 404 nos endpoints com id, 409 no DELETE se você escolheu bloquear.
6. Nos DTOs, ponha `@Schema` com exemplos reais, por exemplo `@Schema(example = "Passeio de catamarã na Praia do Gunga")`.
7. Abra o Swagger e leia como se fosse a primeira vez: dá para usar a API sem olhar o código?
8. Abra o PR e leia o diff antes do merge.

**O que entregar:** PR 7 mesclado.

**Como conferir**

- O Swagger mostra o título da API, os dois grupos (Passeios e Fotos) e uma descrição em cada endpoint.
- Ao clicar em "Try it out" no POST, o corpo de exemplo já vem preenchido com dados que passam na validação.
- As respostas 400 e 404 aparecem documentadas.
- O JSON em `/v3/api-docs` abre sem erro.

---

## Sessão 10 · qua 30/12 · PR 8: README, revisão e tag v0.1

**Objetivo:** fechar a primeira versão do projeto de forma que um recrutador ou outra pessoa consiga entender e rodar.

**Conceitos**

- **README é a vitrine do portfólio.** Quem avalia o seu GitHub lê o README antes do código. Ele precisa dizer o que é, como rodar e o que foi usado.
- **Tag** marca uma versão no Git. `v0.1` diz "primeira versão utilizável". Uma **release** no GitHub é uma tag com notas.
- **Versionamento semântico (SemVer):** `MAIOR.MENOR.CORREÇÃO`. Antes da 1.0, mudanças podem quebrar compatibilidade.

**Passo a passo**

1. Crie a branch `docs/readme`.
2. Escreva o README com estas seções:
   - **Sobre:** uma frase sobre o sistema de passeios.
   - **Tecnologias:** Java 21, Spring Boot 4.1, PostgreSQL, Flyway, springdoc.
   - **Como rodar:** pré-requisitos, o comando do Docker para o banco, a variável `DB_PASSWORD` e o `./gradlew bootRun`.
   - **Endpoints:** a tabela de endpoints e o link local do Swagger.
   - **Decisões:** por que `BigDecimal`, por que `ProblemDetail`, o que acontece com as fotos ao apagar um passeio.
   - **Próximos passos:** testes, front em Angular, Docker, AWS (o roteiro dos próximos blocos).
3. Releia os PRs 1 a 7 na aba de PRs fechados. Anote 3 coisas que você faria diferente hoje e coloque em "Próximos passos" ou abra issues no GitHub para elas.
4. Siga o README do zero numa pasta nova (`git clone` em outro lugar) para ter certeza de que ele funciona.
5. Abra o PR, leia o diff, faça o merge.
6. Crie a tag: `git checkout main`, `git pull`, `git tag -a v0.1 -m "Primeira versão da API de passeios"` e `git push origin v0.1`.
7. No GitHub, crie uma release a partir da tag, com um resumo do que a v0.1 faz.

**O que entregar:** PR 8 mesclado e a release `v0.1` publicada.

**Como conferir**

- Seguindo só o README, numa pasta nova, a API sobe e o Swagger abre.
- A página do repositório mostra a release v0.1.
- O repositório está público (ou pronto para ficar público quando você quiser mostrar).

**Pausa:** 31/12 e 1/1 estão fora do plano. Bom descanso.

---
# Bloco 2: Testes e depuração (4/1 a 8/1)

**Meta do bloco:** testes unitários com JUnit 5 e Mockito na API do bloco 1, testes de integração com `@SpringBootTest`, depurador da IDE (breakpoints, inspeção de variáveis) e leitura de logs.

**Sessões:** 4, 5, 6, 7 e 8/1.

**Por que importa:** a vaga da Experian pede testes unitários, e quase toda entrevista técnica pergunta como você testa o seu código. Uma API com testes no GitHub mostra maturidade.

Todo o bloco fica numa branch por sessão, com um PR cada, como no bloco 1.

---

## Sessão 11 · seg 4/1 · Testes unitários com JUnit 5

**Objetivo:** entender o que é um teste unitário e escrever os primeiros, sem Spring e sem banco.

**Conceitos**

- **Pirâmide de testes:** muitos testes **unitários** (rápidos, testam uma classe isolada), alguns de **integração** (testam partes juntas, com Spring e banco) e poucos **ponta a ponta** (testam o sistema inteiro). Quanto mais alto na pirâmide, mais lento e mais caro de manter.
- **JUnit 5** é o framework de testes padrão em Java. Ele já vem no `spring-boot-starter-test`.
  - `@Test` marca um método de teste.
  - `@BeforeEach` roda antes de cada teste (bom para preparar objetos).
  - `@DisplayName("...")` dá um nome legível ao teste.
  - `@ParameterizedTest` roda o mesmo teste com vários valores.
- **Estrutura AAA (Arrange, Act, Assert):** preparar os dados, executar a ação, conferir o resultado. Separe as três partes com uma linha em branco.
- **AssertJ** (também já incluído) deixa as asserções legíveis: `assertThat(preco).isEqualByComparingTo("120.00")`.
- **Um bom teste** testa uma coisa só, tem nome que diz o que se espera (`deveRecusarPrecoNegativo`) e não depende de outro teste.
- **Onde ficam:** em `src/test/java`, no mesmo pacote da classe testada. Rode com `./gradlew test` ou pelo botão da IDE.

**Passo a passo**

1. Crie a branch `test/unitarios`.
2. Escolha uma lógica pura para testar primeiro: o método `PasseioResponse.de(...)` (conversão de entidade para DTO) e o método `atualizar(...)` da entidade Passeio.
3. Crie `PasseioTest` e escreva um teste que cria um Passeio, chama `atualizar` com valores novos e confere cada campo:
   ```java
   class PasseioTest {
       @Test
       @DisplayName("atualizar troca todos os campos do passeio")
       void atualizarTrocaCampos() {
           Passeio p = new Passeio("Antigo", "desc", "Maceió", LocalDate.of(2026, 1, 10), new BigDecimal("100.00"));

           p.atualizar("Novo", "outra", "Maragogi", LocalDate.of(2026, 2, 1), new BigDecimal("150.00"));

           assertThat(p.getTitulo()).isEqualTo("Novo");
           assertThat(p.getDestino()).isEqualTo("Maragogi");
           assertThat(p.getPreco()).isEqualByComparingTo("150.00");
       }
   }
   ```
4. Escreva um teste para `PasseioResponse.de(...)`.
5. Teste a validação do `PasseioRequest` sem Spring, usando o `Validator` do Bean Validation:
   ```java
   private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

   @Test
   void deveRecusarPrecoNegativo() {
       var req = new PasseioRequest("Gunga", null, "Roteiro", LocalDate.now(), new BigDecimal("-1"));
       assertThat(validator.validate(req)).extracting(v -> v.getPropertyPath().toString()).contains("preco");
   }
   ```
6. Transforme o teste de título em branco num `@ParameterizedTest` com `@ValueSource(strings = {"", " ", "   "})`.
7. Rode `./gradlew test` e veja o relatório.
8. Abra o PR e leia o diff antes do merge.

**O que entregar:** PR com pelo menos 6 testes unitários passando.

**Como conferir**

- `./gradlew test` termina com `BUILD SUCCESSFUL` e mostra o número de testes.
- Mude de propósito uma linha do `atualizar` (por exemplo, esqueça de trocar o destino) e veja o teste falhar. Depois desfaça. Um teste que nunca falha não protege nada.

---

## Sessão 12 · ter 5/1 · Mockito e testes do service

**Objetivo:** testar o `PasseioService` isolado do banco, usando mocks.

**Conceitos**

- **Mock** é um objeto falso que imita uma dependência. Ao testar o service, você não quer um banco de verdade: quer dizer "quando o repository receber `findById(1)`, devolva este passeio" e conferir o que o service fez.
- **Mockito:**
  - `@ExtendWith(MockitoExtension.class)` liga o Mockito ao JUnit.
  - `@Mock` cria o mock (por exemplo, do `PasseioRepository`).
  - `@InjectMocks` cria a classe testada (o service) já com os mocks injetados.
  - `when(...).thenReturn(...)` define o que o mock devolve.
  - `verify(mock).metodo(...)` confere se um método foi chamado.
  - `verify(mock, never()).metodo(...)` confere que **não** foi chamado.
  - `ArgumentCaptor` captura o argumento passado ao mock para você inspecionar.
- **`assertThatThrownBy`** (AssertJ) confere que uma exceção foi lançada.
- **Cobertura de código:** a porcentagem do código que os testes executam. Ferramentas como o **JaCoCo** geram o relatório. Cobertura alta não garante testes bons, mas cobertura baixa mostra o que ninguém testou.

**Passo a passo**

1. Crie a branch `test/service`.
2. Crie `PasseioServiceTest`:
   ```java
   @ExtendWith(MockitoExtension.class)
   class PasseioServiceTest {
       @Mock PasseioRepository repository;
       @InjectMocks PasseioService service;

       @Test
       void buscarDeveLancarQuandoNaoExiste() {
           when(repository.findById(99L)).thenReturn(Optional.empty());

           assertThatThrownBy(() -> service.buscar(99L))
               .isInstanceOf(PasseioNaoEncontradoException.class);
       }
   }
   ```
3. Escreva testes para cada caminho do service:
   - `buscar` quando existe (devolve o DTO certo).
   - `criar` (use `ArgumentCaptor<Passeio>` para conferir o que foi salvo).
   - `atualizar` quando existe e quando não existe.
   - `apagar` quando não existe: confira com `verify(repository, never()).deleteById(any())`.
   - `listar` com `realizados=true`, `false` e `null`: confira qual método do repository foi chamado.
4. Faça o mesmo para o service de fotos, se você criou um.
5. Adicione o plugin do **JaCoCo** ao `build.gradle` (`id 'jacoco'`), rode `./gradlew test jacocoTestReport` e abra `build/reports/jacoco/test/html/index.html`.
6. Veja o que ficou sem cobertura no service e escreva os testes que faltam.
7. Abra o PR e leia o diff antes do merge.

**O que entregar:** PR com os testes do service e o relatório do JaCoCo funcionando.

**Como conferir**

- O `PasseioService` aparece com cobertura de linhas acima de 80% no JaCoCo.
- Os testes rodam em poucos segundos, porque não sobem Spring nem banco.

---

## Sessão 13 · qua 6/1 · Testes do controller com MockMvc

**Objetivo:** testar a camada web (rotas, status HTTP, JSON, validação e erros) sem subir a aplicação inteira.

**Conceitos**

- **`@WebMvcTest(PasseioController.class)`** sobe só a parte web do Spring: o controller, o advice de erros e a conversão de JSON. Nada de banco. É um meio-termo entre unitário e integração, chamado de **teste de fatia** (slice test).
- **`MockMvc`** simula pedidos HTTP sem rede: `mockMvc.perform(get("/api/passeios/1"))`.
- **`@MockitoBean`** coloca um mock do Mockito dentro do contexto do Spring (aqui, o service). Ele substitui o antigo `@MockBean`, que saiu nas versões novas do Spring Boot.
- **`jsonPath("$.titulo")`** lê um campo do JSON da resposta para conferir.
- **No Spring Boot 4,** as anotações de teste de fatia ficaram em módulos próprios. Se a IDE não achar `@WebMvcTest`, adicione o starter de teste do Web MVC (`spring-boot-starter-webmvc-test`) e deixe a IDE importar o pacote certo.

**Passo a passo**

1. Crie a branch `test/controller`.
2. Crie `PasseioControllerTest`:
   ```java
   @WebMvcTest(PasseioController.class)
   class PasseioControllerTest {
       @Autowired MockMvc mockMvc;
       @MockitoBean PasseioService service;

       @Test
       void postInvalidoDeveDevolver400ComCampos() throws Exception {
           mockMvc.perform(post("/api/passeios")
                   .contentType(MediaType.APPLICATION_JSON)
                   .content("""
                       {"titulo": "", "destino": "Maragogi", "data": "2026-03-01", "preco": -5}
                       """))
               .andExpect(status().isBadRequest())
               .andExpect(jsonPath("$.campos.titulo").exists())
               .andExpect(jsonPath("$.campos.preco").exists());
       }
   }
   ```
3. Escreva testes para:
   - `GET /api/passeios/{id}` existente → 200 e os campos certos no JSON.
   - `GET /api/passeios/{id}` inexistente (o mock lança a exceção) → 404 com `ProblemDetail`.
   - `POST` válido → 201 e cabeçalho `Location`.
   - `DELETE` → 204.
   - `GET /api/passeios?realizados=true` → o service recebe `true` (confira com `verify`).
4. Repita o essencial para o controller de fotos.
5. Abra o PR e leia o diff antes do merge.

**O que entregar:** PR com os testes de controller passando.

**Como conferir**

- Os testes conferem status, JSON e chamadas ao service.
- Se você tirar o `@Valid` do controller, o teste do 400 falha (confira e desfaça).

---

## Sessão 14 · qui 7/1 · Testes de integração com @SpringBootTest

**Objetivo:** testar a API de ponta a ponta, com Spring completo e um PostgreSQL de verdade.

**Conceitos**

- **`@SpringBootTest`** sobe a aplicação inteira, como em produção. Com `webEnvironment = RANDOM_PORT`, ela abre numa porta livre e você faz pedidos HTTP reais.
- **Por que um banco real:** bancos em memória (como H2) se comportam diferente do PostgreSQL. O teste de integração precisa do mesmo banco da produção para pegar erros de SQL, de migration e de tipos.
- **Testcontainers** sobe um PostgreSQL num contêiner Docker só durante os testes e apaga no fim. Com `@ServiceConnection`, o Spring Boot aponta a conexão para ele automaticamente. O Flyway roda as suas migrations nele, o que também testa as migrations.
- **`RestClient` ou `TestRestTemplate`** fazem os pedidos HTTP no teste.
- **Isolamento entre testes:** cada teste deve preparar os próprios dados. Limpe as tabelas num `@BeforeEach` ou use dados com identificadores únicos.

**Passo a passo**

1. Crie a branch `test/integracao`.
2. Adicione as dependências do Testcontainers para JUnit e PostgreSQL (no Initializr: "Testcontainers"). Confirme que o Docker está rodando.
3. Crie a classe de teste:
   ```java
   @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
   @Testcontainers
   class PasseioIntegracaoTest {

       @Container
       @ServiceConnection
       static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17");

       @LocalServerPort int porta;

       @Test
       void criarEBuscarPasseio() {
           RestClient client = RestClient.create("http://localhost:" + porta);
           // POST de um passeio, pegue o Location, faça GET e confira os campos
       }
   }
   ```
   O pacote da classe `PostgreSQLContainer` muda conforme a versão do Testcontainers; deixe a IDE importar a que veio com a sua dependência.
4. Escreva 3 testes de integração:
   - Criar e buscar um passeio (fluxo completo).
   - Os dados de exemplo da migration `V2` aparecem em `GET /api/passeios?realizados=true`.
   - Criar um passeio, adicionar fotos, apagar o passeio e conferir o comportamento que você escolheu no PR 5.
5. Rode `./gradlew check` e note quanto tempo os testes de integração levam comparado aos unitários.
6. Abra o PR e leia o diff antes do merge.

**O que entregar:** PR com os testes de integração passando.

**Como conferir**

- Durante o teste, `docker ps` mostra um contêiner do PostgreSQL que some no fim.
- O log do teste mostra o Flyway aplicando as migrations no banco do teste.

---

## Sessão 15 · sex 8/1 · Depurador e leitura de logs

**Objetivo:** saber investigar um erro com o depurador da IDE e com os logs, em vez de espalhar `System.out.println`.

**Conceitos**

- **Breakpoint:** um ponto onde a execução para, para você olhar o estado do programa. Rode a aplicação (ou o teste) em modo **Debug**.
- **Comandos do depurador:**
  - **Step Over:** executa a linha e vai para a próxima.
  - **Step Into:** entra no método chamado na linha.
  - **Step Out:** termina o método atual e volta para quem chamou.
  - **Resume:** segue até o próximo breakpoint.
- **Painéis:** **Variables** (valores atuais), **Watches** (expressões que você quer acompanhar), **Call Stack** (o caminho de chamadas até ali).
- **Breakpoint condicional:** só para quando uma condição é verdadeira (por exemplo, `id == 3`). Útil em laços e listas.
- **Evaluate Expression:** executa um trecho de código no meio da pausa para testar uma hipótese.
- **Logs com SLF4J:** `private static final Logger log = LoggerFactory.getLogger(PasseioService.class);` e depois `log.info("Passeio {} criado", id)`. Use as chaves `{}` em vez de concatenar texto.
- **Níveis de log:** `ERROR` (algo falhou), `WARN` (algo estranho, mas seguiu), `INFO` (eventos importantes), `DEBUG` (detalhes para investigar), `TRACE` (detalhe máximo). Configure por pacote: `logging.level.com.seupacote=DEBUG`.
- **Ler um stack trace:** comece pela primeira linha (o tipo e a mensagem da exceção) e procure a primeira linha que é do **seu** pacote: geralmente é ali o problema. As linhas "Caused by" mais abaixo mostram a causa original.

**Passo a passo**

1. Crie a branch `chore/logs`.
2. Ponha um breakpoint no `criar` do `PasseioService`, rode a aplicação em Debug e faça um POST pelo Swagger. Navegue com Step Into até o repository e olhe a Call Stack.
3. Ponha um breakpoint condicional no laço que converte fotos para DTO, parando só na foto de ordem 2.
4. Rode um teste em modo Debug e use Evaluate Expression para testar uma hipótese.
5. Crie um erro de propósito (por exemplo, troque o nome de uma coluna na entidade), suba a aplicação, leia o stack trace e encontre a causa pela linha "Caused by". Depois desfaça.
6. Adicione logs nos pontos importantes do service: `INFO` ao criar e apagar, `DEBUG` com os filtros da listagem. No advice de erros, registre `WARN` nos 404 e `ERROR` em erros inesperados.
7. Mude `logging.level` para `DEBUG` no seu pacote e veja a diferença. Ative `logging.level.org.hibernate.SQL=DEBUG` para ver o SQL gerado.
8. Abra o PR e leia o diff antes do merge.
9. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** PR com os logs e uma anotação sua com os 3 atalhos de teclado do depurador da sua IDE.

**Como conferir**

- Você consegue achar a causa de um erro só pelo stack trace, sem mexer no código.
- Os logs da aplicação contam a história de um pedido (criou, buscou, apagou) sem poluição.

---
# Bloco 3: Front-end com TypeScript e Angular (11/1 a 21/1)

**Meta do bloco:** revisar HTML, CSS e JavaScript, depois TypeScript e Angular básico. Meta: uma tela em Angular que consome a API do bloco 1. Testes de front com Karma e Jasmine, que a vaga da Experian cita.

**Sessões:** 11, 12, 13, 14, 15, 18, 19, 20 e 21/1.

**Onde fica o código:** crie uma pasta `front` no mesmo repositório da API (ou um repositório separado, se preferir). O plano é ter um projeto só no GitHub, então a pasta no mesmo repositório é o mais simples.

---

## Sessão 16 · seg 11/1 · Revisão de HTML e CSS

**Objetivo:** relembrar a base de HTML e CSS que o Angular usa nos templates.

**Conceitos**

- **HTML semântico:** usar a tag que diz o que o conteúdo é: `header`, `nav`, `main`, `section`, `article`, `footer`, `h1` a `h6`, `ul/li`, `button`, `form`, `label`. Isso ajuda acessibilidade, leitores de tela e SEO.
- **Formulários:** `input` com `type` certo (`text`, `number`, `date`), `label` ligado ao campo com `for` e `id`.
- **Imagens:** `img` sempre com `alt` descrevendo a imagem.
- **CSS:**
  - **Seletores:** tag, `.classe`, `#id`, e a especificidade entre eles.
  - **Box model:** `content`, `padding`, `border`, `margin`. Use `box-sizing: border-box`.
  - **Flexbox:** alinhar itens numa linha ou coluna (`display: flex`, `justify-content`, `align-items`, `gap`).
  - **Grid:** layout em linhas e colunas (`display: grid`, `grid-template-columns: repeat(auto-fill, minmax(250px, 1fr))`), ótimo para uma galeria de cards.
  - **Responsividade:** `@media (max-width: 600px) { ... }` e unidades relativas (`rem`, `%`).

**Passo a passo**

1. Numa pasta de rascunho, crie um `index.html` estático com a "cara" da futura tela: um cabeçalho, uma grade de cards de passeios (título, destino, data, preço) e uma área de detalhe com uma galeria de fotos.
2. Use só HTML e um arquivo `style.css`, com dados escritos à mão.
3. Faça a grade de cards com CSS Grid e a galeria de fotos com Flexbox.
4. Deixe a página responsiva: em tela estreita, um card por linha.
5. Abra o DevTools do navegador (F12), aba Elements, e inspecione o box model de um card.

**O que entregar:** o protótipo estático (vai servir de base visual para o Angular).

**Como conferir**

- A página fica boa no computador e com o DevTools em modo celular.
- Toda imagem tem `alt` e todo campo de formulário tem `label`.

---

## Sessão 17 · ter 12/1 · Revisão de JavaScript moderno

**Objetivo:** relembrar o JavaScript que aparece no dia a dia do Angular, principalmente código assíncrono.

**Conceitos**

- **`let` e `const`** no lugar de `var`. Use `const` por padrão.
- **Arrow functions:** `const dobro = x => x * 2;`
- **Desestruturação e spread:** `const { titulo, preco } = passeio;` e `const copia = { ...passeio, preco: 200 };`
- **Métodos de array:** `map` (transformar), `filter` (filtrar), `find` (achar um), `reduce` (acumular), `sort` (ordenar).
- **Template literals:** `` `Passeio ${titulo} custa ${preco}` ``.
- **Módulos:** `export` e `import` entre arquivos.
- **Assíncrono:** JavaScript não para esperando a rede. Uma **Promise** representa um resultado que vem depois. `async/await` deixa esse código com cara de código normal.
- **`fetch`:** a função nativa para fazer pedidos HTTP.
- **JSON:** `JSON.parse` e `JSON.stringify`.

**Passo a passo**

1. Suba a sua API (`./gradlew bootRun`).
2. No protótipo da sessão anterior, crie um `app.js` que busca os passeios realizados:
   ```javascript
   async function carregarPasseios() {
     const resposta = await fetch('http://localhost:8080/api/passeios?realizados=true');
     if (!resposta.ok) throw new Error(`Erro ${resposta.status}`);
     const dados = await resposta.json();
     return dados.content;
   }
   ```
3. O navegador vai bloquear o pedido por **CORS** (o console mostra o erro). Leia a mensagem com calma: a explicação e a correção vêm na sessão 21. Por enquanto, abra o `app.js` com o Node (`node app.js`, Node 18 ou mais novo já tem `fetch`) para testar a função fora do navegador.
4. Pratique os métodos de array com os dados: filtre os passeios acima de R$ 100, ordene por data, some os preços com `reduce`.
5. Trate o erro com `try/catch` e teste desligando a API.

**O que entregar:** o `app.js` com as funções de busca e as transformações.

**Como conferir:** você consegue explicar o que acontece se tirar o `await` da linha do `fetch` (a variável vira uma Promise, e não os dados).

---

## Sessão 18 · qua 13/1 · TypeScript

**Objetivo:** escrever JavaScript com tipos, que é como o Angular funciona.

**Conceitos**

- **TypeScript** é JavaScript com tipos. Ele é compilado para JavaScript e avisa os erros antes de rodar. Para quem vem do Java, a ideia é familiar.
- **Tipos básicos:** `string`, `number`, `boolean`, `Date`, arrays (`string[]`), `any` (evite) e `unknown`.
- **`interface` e `type`:** descrevem o formato de um objeto. Use para os dados que vêm da API:
  ```typescript
  export interface Passeio {
    id: number;
    titulo: string;
    descricao?: string;   // ? = opcional
    destino: string;
    data: string;         // a API manda a data como texto ISO, "2026-03-01"
    preco: number;
  }
  ```
- **Union types:** `type Status = 'carregando' | 'ok' | 'erro';`
- **Generics:** como em Java: `Array<Passeio>`, `Promise<Passeio[]>`.
- **Classes, `private`, `readonly`:** parecidas com Java.
- **Null safety:** com `strict` ligado, o TypeScript obriga você a tratar `null` e `undefined`. Os operadores `?.` e `??` ajudam: `passeio?.descricao ?? 'Sem descrição'`.
- **`tsconfig.json`:** a configuração do compilador. O Angular já vem com `strict` ligado.

**Passo a passo**

1. Instale o Node.js (versão LTS) e confira com `node -v` e `npm -v`.
2. Numa pasta de rascunho, rode `npm init -y` e `npm install -D typescript`, e crie o `tsconfig.json` com `npx tsc --init`.
3. Converta o `app.js` da sessão anterior para `app.ts`, com as interfaces `Passeio`, `Foto` e `PaginaDePasseios`.
4. Tipifique as funções: `async function carregarPasseios(): Promise<Passeio[]>`.
5. Compile com `npx tsc` e corrija cada erro que aparecer. Leia as mensagens: elas dizem exatamente o que está errado.
6. Escreva uma função genérica `function primeiro<T>(lista: T[]): T | undefined`.

**O que entregar:** o `app.ts` compilando sem erros, com `strict` ligado.

**Como conferir:** troque de propósito `preco: number` por `preco: string` na interface e veja onde o compilador reclama.

---

## Sessão 19 · qui 14/1 · Primeiro projeto Angular e componentes

**Objetivo:** criar o projeto Angular e entender como ele é organizado.

**Conceitos**

- **Angular** é um framework completo para front-end, mantido pelo Google, muito usado em empresas (inclusive bancos e birôs de crédito). Usa TypeScript, componentes, injeção de dependência (como o Spring) e um sistema próprio de rotas e formulários.
- **Angular CLI:** a ferramenta de linha de comando. `ng new` cria o projeto, `ng serve` roda, `ng generate component` cria componentes, `ng test` roda os testes, `ng build` gera os arquivos finais.
- **Componente:** um pedaço da tela com três partes: a classe TypeScript (dados e lógica), o template HTML e o CSS. As versões atuais usam **componentes standalone** (sem `NgModule`), declarando no próprio componente o que ele importa.
- **Signals:** a forma moderna de guardar estado no Angular. `const passeios = signal<Passeio[]>([])`; ler: `passeios()`; mudar: `passeios.set(...)`. A tela se atualiza sozinha quando o signal muda.
- **Estrutura do projeto:** `src/app` (o código), `app.config.ts` (configuração e providers), `app.routes.ts` (rotas), `main.ts` (ponto de entrada).

**Passo a passo**

1. Instale o CLI: `npm install -g @angular/cli` e confira com `ng version`.
2. Na raiz do repositório, crie o projeto: `ng new front` (escolha CSS e responda as outras perguntas com o padrão). Repare qual executor de testes o projeto novo trouxe; isso importa na sessão 24.
3. Rode `cd front` e `ng serve`, e abra `http://localhost:4200`.
4. Abra os arquivos gerados e leia cada um: `main.ts`, `app.config.ts`, `app.ts` (ou `app.component.ts`, conforme a versão) e o template.
5. Gere o primeiro componente: `ng generate component passeios/lista-passeios`.
6. Copie para ele o HTML e o CSS do card do seu protótipo (sessão 16), ainda com dados fixos numa lista na classe.
7. Mostre o componente na tela principal colocando a tag dele no template do `App`.
8. Faça um commit numa branch `feat/front-inicio`.

**O que entregar:** o projeto Angular rodando com o componente da lista mostrando dados fixos.

**Como conferir:** ao salvar uma mudança no template, a página atualiza sozinha no navegador.

---

## Sessão 20 · sex 15/1 · Templates, binding e controle de fluxo

**Objetivo:** dominar como o template conversa com a classe do componente.

**Conceitos**

- **Interpolação:** `{{ passeio.titulo }}` mostra um valor.
- **Property binding:** `[src]="foto.url"` liga uma propriedade do HTML a um valor.
- **Event binding:** `(click)="selecionar(passeio)"` chama um método quando algo acontece.
- **Two-way binding:** `[(ngModel)]="filtro"` (precisa do `FormsModule`), útil em campos simples.
- **Controle de fluxo:** as versões atuais do Angular usam blocos no template:
  ```html
  @if (passeios().length === 0) {
    <p>Nenhum passeio encontrado.</p>
  } @else {
    @for (p of passeios(); track p.id) {
      <app-card-passeio [passeio]="p" (escolhido)="abrir($event)" />
    }
  }
  ```
  O `track` diz ao Angular como identificar cada item, para atualizar só o que mudou.
- **Pipes:** formatam valores no template: `{{ p.preco | currency:'BRL' }}` e `{{ p.data | date:'dd/MM/yyyy' }}`. Para o formato brasileiro, registre o locale `pt-BR` na configuração.
- **Comunicação entre componentes:** `input()` recebe dados do componente pai; `output()` avisa o pai de um evento.

**Passo a passo**

1. Crie um componente `card-passeio` que recebe um passeio com `passeio = input.required<Passeio>()` e mostra título, destino, data e preço formatados.
2. No `lista-passeios`, use `@for` para montar os cards e `@if` para a mensagem de lista vazia.
3. Adicione um campo de busca por destino que filtra a lista na tela (use um `signal` para o texto e um `computed` para a lista filtrada).
4. Faça o card emitir um evento `escolhido` com `output<Passeio>()` ao ser clicado, e mostre no console qual foi.
5. Configure o locale `pt-BR` e confira que o preço aparece como "R$ 120,00".
6. Commit na branch e abra um PR para a `main`.
7. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** PR com a lista de cards, a busca e o evento de clique, ainda com dados fixos.

**Como conferir:** a busca filtra enquanto você digita, e o preço e a data estão no formato brasileiro.

---

## Sessão 21 · seg 18/1 · Services, HttpClient e CORS: a lista de passeios

**Objetivo:** trocar os dados fixos pelos dados reais da API.

**Conceitos**

- **Service no Angular:** uma classe com `@Injectable({ providedIn: 'root' })` que guarda a lógica de acesso a dados. Os componentes pedem o service por injeção (`inject(PasseioService)`), como no Spring.
- **`HttpClient`:** o cliente HTTP do Angular. Ative com `provideHttpClient()` no `app.config.ts`. Ele devolve **Observables** (da biblioteca RxJS): fluxos de dados aos quais você se inscreve.
- **Observable x Promise:** a Promise entrega um valor uma vez; o Observable pode entregar vários e pode ser cancelado. Para um GET simples, a diferença é pequena. Você pode converter para signal com `toSignal(...)`.
- **CORS (Cross-Origin Resource Sharing):** o navegador bloqueia uma página de `localhost:4200` de ler respostas de `localhost:8080`, porque são origens diferentes, a menos que o servidor autorize. Quem autoriza é a **API**, não o front. No Spring, isso se faz com uma configuração de CORS.
- **Variáveis de ambiente do front:** guarde a URL da API num arquivo de configuração (`environment`) em vez de espalhar pelo código.

**Passo a passo**

1. **Na API (Java)**, crie a branch `feat/cors` e adicione uma configuração:
   ```java
   @Configuration
   public class CorsConfig implements WebMvcConfigurer {
       @Override
       public void addCorsMappings(CorsRegistry registry) {
           registry.addMapping("/api/**")
                   .allowedOrigins("http://localhost:4200")
                   .allowedMethods("GET", "POST", "PUT", "DELETE");
       }
   }
   ```
   Abra o PR na API e faça o merge.
2. **No front**, adicione `provideHttpClient()` em `app.config.ts`.
3. Crie as interfaces `Passeio`, `Foto` e `PaginaDePasseios` num arquivo `models.ts` (reaproveite as da sessão 18).
4. Gere o service: `ng generate service passeios/passeio` e escreva:
   ```typescript
   @Injectable({ providedIn: 'root' })
   export class PasseioService {
     private http = inject(HttpClient);
     private base = 'http://localhost:8080/api/passeios';

     listarRealizados(pagina = 0) {
       return this.http.get<PaginaDePasseios>(`${this.base}?realizados=true&page=${pagina}&size=9`);
     }
   }
   ```
5. No `lista-passeios`, chame o service e guarde o resultado num signal. Mostre "Carregando..." enquanto espera e uma mensagem amigável se a API estiver fora do ar.
6. Adicione botões "Anterior" e "Próxima" usando os dados de paginação que a API devolve.
7. Commit e PR no front.

**O que entregar:** dois PRs: o de CORS na API e o da lista real no front.

**Como conferir**

- A tela mostra os passeios de exemplo da migration `V2`.
- Na aba Network do DevTools, aparece o pedido para `localhost:8080` com status 200.
- Com a API desligada, a tela mostra a mensagem de erro e não fica em branco.

---

## Sessão 22 · ter 19/1 · Rotas: a tela de detalhe com fotos

**Objetivo:** abrir um passeio numa página própria e ver as fotos dele.

**Conceitos**

- **Router:** o Angular troca de "página" sem recarregar o navegador. As rotas ficam em `app.routes.ts`:
  ```typescript
  export const routes: Routes = [
    { path: '', redirectTo: 'passeios', pathMatch: 'full' },
    { path: 'passeios', component: ListaPasseios },
    { path: 'passeios/:id', component: DetalhePasseio },
    { path: '**', component: NaoEncontrado },
  ];
  ```
- **`<router-outlet />`** é o lugar do template onde a página da rota atual aparece.
- **`routerLink`** cria links entre páginas: `<a [routerLink]="['/passeios', p.id]">`.
- **Parâmetros de rota:** o `:id` da URL chega ao componente. Uma forma simples é ligar `withComponentInputBinding()` no `provideRouter` e declarar `id = input.required<string>()` no componente.
- **Lazy loading:** com `loadComponent`, o código de uma página só é baixado quando alguém a abre. Bom para projetos maiores.

**Passo a passo**

1. Crie a branch `feat/detalhe`.
2. Gere os componentes `detalhe-passeio` e `nao-encontrado`.
3. Configure as rotas acima e ponha o `<router-outlet />` no template principal.
4. No service, adicione `buscar(id: number)` que chama `GET /api/passeios/{id}` (o detalhe com fotos do PR 5).
5. No `detalhe-passeio`, carregue o passeio pelo id da rota e mostre: título, destino, data, preço, descrição e uma galeria com as fotos em ordem, cada uma com a legenda.
6. Torne cada card da lista um link para o detalhe, e ponha um link "Voltar" no detalhe.
7. Trate o 404: se a API devolver 404, mostre "Passeio não encontrado".
8. Commit e PR.

**O que entregar:** PR com a navegação lista → detalhe → lista funcionando.

**Como conferir**

- Clicar num card abre `/passeios/3` com as fotos.
- Digitar `/passeios/9999` na barra mostra a mensagem de não encontrado.
- Recarregar a página do detalhe (F5) continua funcionando.

---

## Sessão 23 · qua 20/1 · Formulário reativo: cadastrar passeio

**Objetivo:** criar passeios pela tela, com validação no front e tratamento dos erros que a API devolve.

**Conceitos**

- **Dois tipos de formulário no Angular:** *template-driven* (com `ngModel`, para formulários simples) e **reativo** (definido no TypeScript, mais testável e mais usado em empresas). Use o reativo.
- **`FormGroup`, `FormControl` e `Validators`:**
  ```typescript
  form = new FormGroup({
    titulo: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.maxLength(150)] }),
    destino: new FormControl('', { nonNullable: true, validators: [Validators.required] }),
    data: new FormControl('', { nonNullable: true, validators: [Validators.required] }),
    preco: new FormControl<number | null>(null, [Validators.required, Validators.min(0.01)]),
    descricao: new FormControl('', { nonNullable: true }),
  });
  ```
- **Validação nos dois lados:** o front valida para dar resposta rápida ao usuário; a API valida porque não pode confiar em quem chama. As regras devem ser as mesmas.
- **Estados do campo:** `invalid`, `touched`, `dirty`. Mostre o erro só depois que o usuário mexeu no campo.
- **Erros da API:** o `ProblemDetail` do PR 4 tem o mapa `campos`. O front pode mostrar cada mensagem ao lado do campo certo.

**Passo a passo**

1. Crie a branch `feat/form-passeio`.
2. Adicione `allowedMethods` com `POST` no CORS da API, se ainda não tiver.
3. Gere o componente `form-passeio` e a rota `passeios/novo`.
4. Monte o formulário reativo com os campos acima e um botão "Salvar" desabilitado enquanto o formulário for inválido.
5. Mostre as mensagens de erro de cada campo (por exemplo, "O título é obrigatório").
6. No service, crie `criar(dados)` que faz o POST. Ao dar certo, navegue para o detalhe do passeio novo.
7. Ao dar 400, leia `erro.error.campos` e mostre as mensagens da API nos campos.
8. Teste desligando a validação do front (comente um `Validators.required`) para ver a API recusando e a tela mostrando o erro dela. Depois volte.
9. Commit e PR.

**O que entregar:** PR com o cadastro de passeio funcionando de ponta a ponta.

**Como conferir:** o passeio criado pela tela aparece na lista (se tiver data no passado) e no banco.

---

## Sessão 24 · qui 21/1 · Testes de front com Jasmine e Karma

**Objetivo:** escrever testes de componente e de service no Angular.

**Conceitos**

- **Jasmine** é o framework de testes: `describe` agrupa testes, `it` define um teste, `expect(...).toBe(...)` confere, `beforeEach` prepara. **Karma** é o executor que roda esses testes num navegador. A vaga da Experian cita os dois.
- **Versões recentes do Angular** criam projetos novos com outro executor (Vitest). A forma de escrever (`describe`, `it`, `expect`, `beforeEach`) é quase a mesma. Se o seu projeto veio com Vitest, escreva os testes nele e, para praticar Karma, leia a página "Testing" da documentação do Angular, que explica como configurar o Karma num projeto. O que conta na entrevista é você saber testar componentes e services.
- **`TestBed`:** monta um ambiente de teste do Angular com o componente e os providers que ele precisa.
- **`ComponentFixture`:** dá acesso ao componente e ao HTML renderizado. Depois de mudar dados, chame `fixture.detectChanges()` para a tela atualizar.
- **Testar o service HTTP sem rede:** `provideHttpClientTesting()` e `HttpTestingController` interceptam os pedidos. Você confere a URL chamada e responde com dados falsos.
- **Testar componente que usa service:** forneça um service falso (um objeto com os métodos que devolvem `of(dados)`).

**Passo a passo**

1. Crie a branch `test/front`.
2. Rode `ng test` e veja os testes gerados automaticamente (alguns podem falhar porque os componentes mudaram; conserte ou apague os que não fazem sentido).
3. Teste o `PasseioService`:
   ```typescript
   describe('PasseioService', () => {
     let service: PasseioService;
     let http: HttpTestingController;

     beforeEach(() => {
       TestBed.configureTestingModule({
         providers: [provideHttpClient(), provideHttpClientTesting()],
       });
       service = TestBed.inject(PasseioService);
       http = TestBed.inject(HttpTestingController);
     });

     it('busca os passeios realizados', () => {
       service.listarRealizados().subscribe(pagina => {
         expect(pagina.content.length).toBe(1);
       });
       const req = http.expectOne(r => r.url.includes('realizados=true'));
       expect(req.request.method).toBe('GET');
       req.flush({ content: [{ id: 1, titulo: 'Gunga' }], page: { totalElements: 1 } });
     });
   });
   ```
4. Teste o `card-passeio`: passe um passeio pelo input e confira que o título aparece no HTML e o preço está formatado.
5. Teste o `lista-passeios` com um service falso: lista vazia mostra a mensagem certa; lista com itens mostra um card por item.
6. Teste o formulário: com o título vazio, o botão Salvar fica desabilitado.
7. Commit e PR.

**O que entregar:** PR com pelo menos 6 testes de front passando.

**Como conferir:** `ng test` termina com todos os testes verdes; quebre um template de propósito e veja o teste falhar.

---

# Sexta, 22/1: candidatura à Experian

## Sessão 25 · sex 22/1 · Atualizar o currículo e se candidatar

**Horário:** das 18h às 20h30 (a agenda tem um lembrete no dia anterior).

**A vaga:** Engenheiro(a) Fullstack Java e Angular Júnior, Experian. Remota, aceita graduação em andamento. Segundo o site eu.dev.br, fica aberta até 1/2/2027. O link da vaga está no evento da agenda de 22/1 e no e-mail do plano, de 14/12.

**Objetivo:** mandar uma candidatura que mostre, com provas, que você faz o que a vaga pede.

**Conceitos**

- **Leia a vaga como uma lista de requisitos.** Para cada um, tenha uma prova: um trecho do projeto, um PR, um teste.
- **O currículo de dev júnior** é curto (1 página, no máximo 2), começa por um resumo de 3 linhas, depois habilidades, projetos e experiência. Para quem está mudando de área (de QA e suporte para dev), o **projeto** é a experiência mais importante: deixe-o perto do topo.
- **Sua experiência com testes é um diferencial.** Anos de automação de testes e JUnit/Mockito mostram que você entende qualidade, algo que muitos júniores não têm.
- **Palavras-chave:** muitas empresas usam sistemas que filtram currículos por termos da vaga. Use os mesmos nomes que a vaga usa (Java, Spring Boot, Angular, REST, testes unitários).

**Passo a passo**

1. Abra a vaga e copie os requisitos para uma lista. Ao lado de cada um, escreva onde no seu projeto ele aparece.
2. Atualize o README do repositório com as novidades: testes (blocos 2) e a tela em Angular (bloco 3), com prints da tela.
3. Atualize o currículo:
   - Resumo: desenvolvedor Java em formação (Engenharia de Software), com experiência em qualidade de software e testes automatizados.
   - Projeto em destaque: API de passeios (Java 21, Spring Boot, PostgreSQL, Flyway, JUnit 5, Mockito, Testcontainers) com front em Angular e TypeScript, testes com Jasmine. Link do GitHub.
   - Habilidades na ordem que a vaga pede.
4. Exporte em PDF e confira se os links funcionam.
5. Faça a candidatura pela página da vaga. Se houver campo de mensagem, escreva 3 ou 4 linhas ligando o seu projeto aos requisitos.
6. Registre na sua planilha de vagas: data, status e o que você mandou.

**O que entregar:** candidatura enviada até 1/2/2027.

**Como conferir:** cada requisito da vaga tem uma prova no currículo ou no GitHub.

---
# Bloco 4: NoSQL com MongoDB (25/1 a 29/1)

**Meta do bloco:** conceitos de bancos não relacionais (documentos, chave-valor) e quando usar cada um. Acrescentar MongoDB à API com Spring Data MongoDB, por exemplo para guardar logs ou histórico.

**Sessões:** 25, 26, 27, 28 e 29/1.

**O que vamos construir:** um **histórico de visualizações** dos passeios. Cada vez que alguém abre o detalhe de um passeio, a API grava um documento no MongoDB (qual passeio, quando, de onde). Depois, um endpoint mostra os passeios mais vistos. É um caso típico de NoSQL: muitos registros pequenos, gravados o tempo todo, que não precisam de relacionamentos complexos.

---

## Sessão 26 · seg 25/1 · Conceitos de NoSQL

**Objetivo:** entender os tipos de banco não relacional e saber quando usar cada um.

**Conceitos**

- **NoSQL** ("not only SQL") é o nome para bancos que não usam o modelo de tabelas com relacionamentos. Eles trocam parte das garantias e da flexibilidade de consulta do SQL por escala, velocidade ou um modelo de dados mais natural para certos casos.
- **Os quatro tipos principais:**
  - **Documentos** (MongoDB, Couchbase): guardam objetos parecidos com JSON. Bom para dados com formato que varia, catálogos, perfis, logs.
  - **Chave-valor** (Redis, DynamoDB): uma chave aponta para um valor. Muito rápido. Bom para cache, sessões, contadores.
  - **Colunares** (Cassandra): otimizados para gravar muito e ler por chave em grande escala. Bom para séries temporais e eventos.
  - **Grafos** (Neo4j): guardam nós e ligações. Bom para redes sociais, recomendações, rotas.
- **Teorema CAP:** num sistema distribuído com falha de rede, você escolhe entre **consistência** (todos veem o mesmo dado) e **disponibilidade** (todos recebem resposta). Bancos diferentes fazem escolhas diferentes.
- **ACID x BASE:** bancos relacionais garantem transações ACID (atomicidade, consistência, isolamento, durabilidade). Muitos NoSQL aceitam **consistência eventual**: o dado fica igual em todos os lugares depois de um tempo.
- **Schema flexível:** no MongoDB, dois documentos da mesma coleção podem ter campos diferentes. Isso é liberdade, mas também responsabilidade: a validação passa para a aplicação.
- **Quando continuar no SQL:** dados com muitos relacionamentos e regras de integridade, como dinheiro e pedidos. O passeio e as fotos continuam no PostgreSQL; o histórico vai para o MongoDB. Usar os dois juntos se chama **persistência poliglota**.

**Passo a passo**

1. Leia a página "What is NoSQL?" da documentação do MongoDB.
2. Monte uma tabela sua com os 4 tipos, um exemplo de uso real e um banco de cada tipo.
3. Para cada um destes casos, decida SQL ou NoSQL (e qual tipo) e justifique numa linha: carrinho de compras, sessão de login, extrato bancário, catálogo de produtos com atributos diferentes, "amigos de amigos", log de cliques.
4. Escreva por que o histórico de visualizações combina com documentos e por que o passeio fica no PostgreSQL.

**O que entregar:** a tabela e as justificativas (vão ajudar em entrevistas, onde essa pergunta é comum).

**Como conferir:** você consegue explicar em 1 minuto a diferença entre um banco de documentos e um relacional, com um exemplo.

---

## Sessão 27 · ter 26/1 · MongoDB na prática com mongosh

**Objetivo:** subir um MongoDB e fazer operações de CRUD direto no shell.

**Conceitos**

- **Estrutura:** um servidor tem **bancos**; um banco tem **coleções** (o equivalente a tabelas); uma coleção tem **documentos** (o equivalente a linhas), guardados em **BSON** (um JSON binário com mais tipos, como datas).
- **`_id`:** todo documento tem um. Se você não mandar, o MongoDB gera um `ObjectId`.
- **Comandos principais no `mongosh`:**
  - `insertOne`, `insertMany`
  - `find(filtro, projeção)`, `findOne`
  - `updateOne(filtro, { $set: {...} })`, `$inc` para somar
  - `deleteOne`, `deleteMany`
  - Operadores de filtro: `$gt`, `$lt`, `$in`, `$regex`
  - `sort`, `limit`, `countDocuments`

**Passo a passo**

1. Suba o MongoDB com Docker:
   ```
   docker run --name passeios-mongo -p 27017:27017 -d mongo:8
   ```
2. Entre no shell: `docker exec -it passeios-mongo mongosh`.
3. Crie o banco e insira visualizações de exemplo:
   ```javascript
   use passeios
   db.visualizacoes.insertMany([
     { passeioId: 1, titulo: "Praia do Gunga", vistoEm: new Date(), origem: "web" },
     { passeioId: 1, titulo: "Praia do Gunga", vistoEm: new Date(), origem: "app" },
     { passeioId: 2, titulo: "Maragogi", vistoEm: new Date(), origem: "web" }
   ])
   ```
4. Pratique as consultas: todas as visualizações do passeio 1; só as de origem "web"; as 2 mais recentes (`sort({ vistoEm: -1 }).limit(2)`); quantas existem.
5. Atualize um documento com `$set` e outro com `$inc` num campo `contador`.
6. Faça uma agregação para contar visualizações por passeio:
   ```javascript
   db.visualizacoes.aggregate([
     { $group: { _id: "$passeioId", total: { $sum: 1 } } },
     { $sort: { total: -1 } }
   ])
   ```
7. Instale o **MongoDB Compass** (interface gráfica) e veja os mesmos dados.

**O que entregar:** um arquivo `mongo-pratica.js` no repositório (pasta `docs/`) com os comandos que você usou e o que cada um faz.

**Como conferir:** a agregação devolve o passeio 1 com total 2 no topo.

---

## Sessão 28 · qua 27/1 · Modelagem de documentos e índices

**Objetivo:** decidir como desenhar os documentos e deixar as consultas rápidas.

**Conceitos**

- **Embutir ou referenciar:** a decisão central da modelagem em documentos.
  - **Embutir:** guardar os dados relacionados dentro do documento (por exemplo, as fotos dentro do passeio). Uma leitura traz tudo. Bom quando os dados são lidos juntos e a lista não cresce sem limite.
  - **Referenciar:** guardar só o id do outro documento. Bom quando a lista cresce muito ou o dado é compartilhado.
  - Regra prática: **modele pelo jeito que os dados são lidos**, não pelo jeito que eles se relacionam.
- **Desnormalização:** repetir um dado (como o título do passeio na visualização) para não precisar de outra consulta. Em SQL isso é evitado; em documentos, é comum quando o dado muda pouco.
- **Limite de documento:** 16 MB. Uma lista que cresce para sempre não deve ficar dentro de um documento.
- **Índices:** sem índice, o MongoDB lê a coleção inteira (**COLLSCAN**). Com índice, vai direto (**IXSCAN**). Índices aceleram leitura, mas deixam a escrita um pouco mais lenta e ocupam espaço.
- **Índice composto:** `{ passeioId: 1, vistoEm: -1 }` serve para "visualizações do passeio X, das mais recentes". A ordem dos campos importa.
- **Índice TTL:** apaga documentos sozinho depois de um tempo. Perfeito para logs: "guarde visualizações por 90 dias".

**Passo a passo**

1. Desenhe o documento final da visualização:
   ```json
   {
     "_id": "ObjectId(...)",
     "passeioId": 1,
     "titulo": "Praia do Gunga",
     "vistoEm": "2027-01-27T21:00:00Z",
     "origem": "web"
   }
   ```
   Escreva no `docs/` por que o título está repetido (desnormalização) e por que as visualizações **não** ficam embutidas num documento do passeio (a lista cresce sem limite).
2. Insira uns 1.000 documentos de teste com um laço no `mongosh`.
3. Rode `db.visualizacoes.find({ passeioId: 1 }).sort({ vistoEm: -1 }).explain("executionStats")` e anote o `stage` e `totalDocsExamined`.
4. Crie o índice composto: `db.visualizacoes.createIndex({ passeioId: 1, vistoEm: -1 })`.
5. Rode o `explain` de novo e compare (deve aparecer IXSCAN e bem menos documentos examinados).
6. Crie um índice TTL de 90 dias no campo `vistoEm`: `db.visualizacoes.createIndex({ vistoEm: 1 }, { expireAfterSeconds: 7776000 })`.

**O que entregar:** as anotações de modelagem e os resultados do `explain` antes e depois, em `docs/`.

**Como conferir:** você consegue dizer quando embutiria e quando referenciaria, com um exemplo de cada.

---

## Sessão 29 · qui 28/1 · Spring Data MongoDB na API

**Objetivo:** fazer a API gravar uma visualização no MongoDB cada vez que o detalhe de um passeio é aberto.

**Conceitos**

- **Spring Data MongoDB** funciona como o Spring Data JPA: você declara uma interface de repository e o Spring gera a implementação.
- **`@Document(collection = "visualizacoes")`** marca a classe que vira documento. `@Id` com `String` recebe o `ObjectId`.
- **`@Indexed`** e `@CompoundIndex` declaram índices no código.
- **`MongoRepository<Visualizacao, String>`** traz `save`, `findAll` etc., e aceita consultas pelo nome do método (`findByPasseioIdOrderByVistoEmDesc`).
- **`MongoTemplate`** serve para consultas mais complexas, como agregações.
- **Configuração da conexão:** no Spring Boot 4, a propriedade é `spring.mongodb.uri` (nas versões 3 era `spring.data.mongodb.uri`). Se a conexão não funcionar, confira o nome da propriedade na documentação da sua versão.
- **Não deixe o histórico atrapalhar o usuário:** se o MongoDB estiver fora do ar, o detalhe do passeio deve continuar funcionando. Grave a visualização num `try/catch` com log de aviso.

**Passo a passo**

1. Crie a branch `feat/historico`.
2. Adicione o starter do Spring Data MongoDB (no Initializr: "Spring Data MongoDB").
3. Configure: `spring.mongodb.uri=mongodb://localhost:27017/passeios`.
4. Crie o documento:
   ```java
   @Document(collection = "visualizacoes")
   @CompoundIndex(def = "{'passeioId': 1, 'vistoEm': -1}")
   public class Visualizacao {
       @Id private String id;
       private Long passeioId;
       private String titulo;
       private Instant vistoEm;
       private String origem;
       // construtor e getters
   }
   ```
5. Crie o `VisualizacaoRepository extends MongoRepository<Visualizacao, String>`.
6. Crie o `HistoricoService` com `registrar(Passeio p, String origem)`, protegido por `try/catch` e log de `WARN` em caso de falha.
7. No `GET /api/passeios/{id}`, chame `registrar` depois de achar o passeio. Pegue a origem de um cabeçalho opcional (por exemplo, `X-Origem`), com "web" como padrão.
8. Abra alguns detalhes pelo Swagger e confira os documentos no Compass.
9. Desligue o MongoDB (`docker stop passeios-mongo`) e confira que o detalhe continua funcionando, só com um aviso no log.

**O que entregar:** a gravação do histórico funcionando (o PR fecha na próxima sessão).

**Como conferir:** cada GET no detalhe cria um documento novo na coleção `visualizacoes`.

---

## Sessão 30 · sex 29/1 · Endpoint do histórico, testes e PR

**Objetivo:** expor o histórico pela API, testar e fechar o bloco.

**Conceitos**

- **Agregação com Spring:** `MongoTemplate` com `Aggregation.newAggregation(group("passeioId").count().as("total"), sort(...), limit(...))` monta o mesmo `$group` da sessão 27.
- **Teste de fatia `@DataMongoTest`:** sobe só a parte do MongoDB. Com Testcontainers (`MongoDBContainer` com `@ServiceConnection`), roda num Mongo de verdade, como no bloco 2.

**Passo a passo**

1. Crie `GET /api/passeios/{id}/visualizacoes?limite=20`: as visualizações mais recentes de um passeio.
2. Crie `GET /api/passeios/mais-vistos?limite=5`: os passeios mais vistos, usando agregação. Devolva um DTO `PasseioMaisVisto(passeioId, titulo, total)`.
3. Escreva um teste com `@DataMongoTest` e Testcontainers para o repository e a agregação.
4. Escreva um teste unitário para o `HistoricoService` confirmando que uma falha do repository não propaga a exceção.
5. Documente os novos endpoints com `@Operation` (como no PR 7).
6. Atualize o README: o MongoDB como novo pré-requisito e o comando do Docker para subi-lo.
7. Abra o PR, leia o diff, faça o merge.
8. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** PR do histórico mesclado.

**Como conferir**

- `GET /api/passeios/mais-vistos` devolve os passeios em ordem de visualizações.
- `./gradlew check` passa com os testes novos.

---
# Bloco 5: Docker, CI e AWS (1/2 a 19/2)

**Meta do bloco:** Docker e Docker Compose para a API e os bancos, pipeline no GitHub Actions rodando os testes, e publicar a API na AWS (EC2 ou Elastic Beanstalk, S3). Se sobrar tempo, estudar para a certificação AWS Cloud Practitioner.

**Sessões:** 1, 2, 3, 4, 5, 10, 11, 12, 15, 16, 17, 18 e 19/2 (sem 8 e 9/2, Carnaval).

**Atenção a custos:** a AWS cobra pelo que fica ligado. As regras do nível gratuito mudaram em 2025 (contas novas recebem créditos por tempo limitado). Antes de criar qualquer recurso, leia a página atual do AWS Free Tier e crie o alerta de orçamento da sessão 36. Desligue o que não estiver usando.

---

## Sessão 31 · seg 1/2 · Docker: conceitos e primeiros comandos

**Objetivo:** entender o que é um contêiner e usar o Docker com segurança.

**Conceitos**

- **Contêiner** é um processo isolado que leva junto tudo de que precisa para rodar (bibliotecas, configuração). Ele resolve o "na minha máquina funciona": a mesma imagem roda igual no seu computador, no CI e na nuvem.
- **Contêiner x máquina virtual:** a VM simula um computador inteiro, com sistema operacional próprio; o contêiner divide o núcleo do sistema da máquina e é muito mais leve.
- **Imagem** é o molde (somente leitura); **contêiner** é uma instância rodando dessa imagem. Uma imagem é feita de **camadas**, reaproveitadas entre imagens.
- **Registro** (Docker Hub, GitHub Container Registry, Amazon ECR) é onde as imagens ficam guardadas.
- **Volume** guarda dados fora do contêiner, para não sumirem quando ele é apagado (essencial para bancos).
- **Rede:** contêineres na mesma rede se encontram pelo nome.
- **Portas:** `-p 8080:8080` liga a porta da sua máquina (esquerda) à porta do contêiner (direita).

**Passo a passo**

1. Liste o que já existe: `docker ps -a`, `docker images`.
2. Rode e explore um contêiner: `docker run -it --rm eclipse-temurin:21-jre bash` e, dentro, `java -version`. Saia com `exit` (o `--rm` apaga o contêiner ao sair).
3. Veja logs e entre num contêiner em execução: `docker logs passeios-db` e `docker exec -it passeios-db bash`.
4. Recrie o PostgreSQL com um volume nomeado, para os dados sobreviverem:
   ```
   docker rm -f passeios-db
   docker run --name passeios-db -e POSTGRES_DB=passeios -e POSTGRES_USER=passeios \
     -e POSTGRES_PASSWORD=troque-esta-senha -p 5432:5432 -v passeios-pgdata:/var/lib/postgresql/data -d postgres:17
   ```
5. Apague o contêiner e crie de novo com o mesmo volume: os dados continuam lá.
6. Limpe o que não usa: `docker system df` mostra o espaço e `docker image prune` apaga imagens soltas.

**O que entregar:** uma "cola" sua com os 15 comandos do Docker mais usados e o que cada um faz, em `docs/docker.md`.

**Como conferir:** você consegue explicar a diferença entre imagem, contêiner e volume.

---

## Sessão 32 · ter 2/2 · Dockerfile da API

**Objetivo:** empacotar a API numa imagem Docker.

**Conceitos**

- **Dockerfile** é a receita da imagem. Instruções principais: `FROM` (imagem base), `WORKDIR` (pasta de trabalho), `COPY` (copiar arquivos), `RUN` (executar comando durante o build), `EXPOSE` (documentar a porta), `ENTRYPOINT` (comando ao iniciar).
- **Build em múltiplos estágios (multi-stage):** o primeiro estágio tem o JDK e o Gradle para compilar; o segundo só tem o JRE e o `.jar`. A imagem final fica menor e sem ferramentas de build.
- **Cache de camadas:** o Docker reaproveita camadas que não mudaram. Copiar o `build.gradle` e `settings.gradle` e baixar as dependências **antes** de copiar o código faz o build seguinte ser muito mais rápido.
- **`.dockerignore`:** como o `.gitignore`, evita mandar `build/`, `.gradle/`, `.git/` e `front/node_modules/` para o build.
- **Configuração por variável de ambiente:** o Spring Boot lê `SPRING_DATASOURCE_URL` como `spring.datasource.url`. Assim a mesma imagem roda em qualquer ambiente.
- **Não rodar como root:** por segurança, crie um usuário sem privilégios na imagem final.

**Passo a passo**

1. Crie a branch `feat/docker`.
2. Crie o `.dockerignore` com `build/`, `.gradle/`, `.git/`, `.idea/`, `front/`.
3. Crie o `Dockerfile` na raiz:
   ```dockerfile
   FROM eclipse-temurin:21-jdk AS build
   WORKDIR /app
   COPY gradle gradle
   COPY gradlew build.gradle settings.gradle ./
   RUN ./gradlew dependencies --no-daemon
   COPY src src
   RUN ./gradlew bootJar -x test --no-daemon

   FROM eclipse-temurin:21-jre
   WORKDIR /app
   RUN useradd --system --uid 1001 app
   COPY --from=build /app/build/libs/*-SNAPSHOT.jar app.jar
   USER app
   EXPOSE 8080
   ENTRYPOINT ["java", "-jar", "app.jar"]
   ```
   Os testes não rodam aqui porque rodam no CI (sessão 34).
4. Construa: `docker build -t passeios-api:local .` e veja o tamanho com `docker images`.
5. Rode a imagem apontando para o banco da sua máquina:
   ```
   docker run --rm -p 8080:8080 \
     -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/passeios \
     -e DB_PASSWORD=troque-esta-senha passeios-api:local
   ```
   No Linux, se `host.docker.internal` não funcionar, adicione `--add-host=host.docker.internal:host-gateway`.
6. Mude uma linha do código e construa de novo: repare que a camada de dependências veio do cache.

**O que entregar:** o Dockerfile e o `.dockerignore` commitados (o PR fecha na próxima sessão, junto com o Compose).

**Como conferir:** com a API rodando no contêiner, o Swagger abre em `localhost:8080`.

---

## Sessão 33 · qua 3/2 · Docker Compose: API e bancos juntos

**Objetivo:** subir a API, o PostgreSQL e o MongoDB com um comando só.

**Conceitos**

- **Docker Compose** descreve vários contêineres num arquivo YAML (`compose.yaml`) e sobe todos juntos, numa rede própria onde cada serviço é encontrado pelo nome (`db`, `mongo`).
- **`depends_on` com `healthcheck`:** a API só deve subir quando o banco estiver pronto para conexões, não só quando o contêiner do banco começou.
- **Arquivo `.env`:** o Compose lê variáveis dele. Assim, as senhas ficam fora do YAML e fora do Git (ponha o `.env` no `.gitignore` e commite um `.env.example` sem valores reais).

**Passo a passo**

1. Crie o `compose.yaml`:
   ```yaml
   services:
     db:
       image: postgres:17
       environment:
         POSTGRES_DB: passeios
         POSTGRES_USER: passeios
         POSTGRES_PASSWORD: ${DB_PASSWORD}
       volumes:
         - pgdata:/var/lib/postgresql/data
       healthcheck:
         test: ["CMD-SHELL", "pg_isready -U passeios -d passeios"]
         interval: 5s
         retries: 10

     mongo:
       image: mongo:8
       volumes:
         - mongodata:/data/db

     api:
       build: .
       ports:
         - "8080:8080"
       environment:
         SPRING_DATASOURCE_URL: jdbc:postgresql://db:5432/passeios
         SPRING_DATASOURCE_USERNAME: passeios
         DB_PASSWORD: ${DB_PASSWORD}
         SPRING_MONGODB_URI: mongodb://mongo:27017/passeios
       depends_on:
         db:
           condition: service_healthy
         mongo:
           condition: service_started

   volumes:
     pgdata:
     mongodata:
   ```
2. Crie o `.env` com `DB_PASSWORD=...` e o `.env.example` com `DB_PASSWORD=defina-uma-senha`.
3. Pare os contêineres soltos das sessões anteriores e suba tudo: `docker compose up -d --build`.
4. Acompanhe: `docker compose ps` e `docker compose logs -f api`.
5. Teste a API pelo Swagger e confira que o histórico grava no MongoDB do Compose.
6. Derrube com `docker compose down` (os dados ficam nos volumes) e suba de novo.
7. Atualize o README: "Como rodar" vira só `cp .env.example .env`, editar a senha e `docker compose up -d --build`.
8. Abra o PR (Dockerfile + Compose + README), leia o diff, faça o merge.

**O que entregar:** PR do Docker mesclado.

**Como conferir:** numa pasta nova, `git clone`, criar o `.env` e `docker compose up -d --build` deixa tudo funcionando, sem instalar Java nem bancos.

---

## Sessão 34 · qui 4/2 · GitHub Actions: CI rodando os testes

**Objetivo:** fazer o GitHub rodar os testes a cada push e a cada PR.

**Conceitos**

- **CI (Integração Contínua):** cada mudança é compilada e testada automaticamente. Se algo quebrar, você descobre no PR, antes do merge.
- **CD (Entrega/Implantação Contínua):** o passo seguinte, publicar automaticamente. Aqui faremos só o CI; o deploy será manual na EC2.
- **GitHub Actions:** os pipelines ficam em `.github/workflows/*.yml`.
  - **workflow:** o arquivo inteiro; **on:** os eventos que disparam (push, pull_request).
  - **job:** um conjunto de passos que roda numa máquina (`runs-on: ubuntu-latest`).
  - **step:** um comando (`run:`) ou uma action pronta (`uses:`).
- **Testcontainers no CI:** as máquinas `ubuntu-latest` do GitHub já têm Docker, então os testes de integração do bloco 2 rodam sem mudança.
- **Proteção de branch:** você pode exigir que o CI passe antes de liberar o merge na `main`.

**Passo a passo**

1. Crie a branch `ci/testes`.
2. Crie `.github/workflows/ci.yml`:
   ```yaml
   name: CI

   on:
     push:
       branches: [main]
     pull_request:

   jobs:
     api:
       runs-on: ubuntu-latest
       steps:
         - uses: actions/checkout@v4
         - uses: actions/setup-java@v4
           with:
             distribution: temurin
             java-version: '21'
             cache: gradle
         - name: Build e testes
           run: ./gradlew check --no-daemon
   ```
   As versões das actions (`@v4`) podem ter atualização; confira no README de cada uma.
3. Se o `gradlew` não estiver executável no Git, rode `git update-index --chmod=+x gradlew` e commite.
4. Faça push e abra o PR: a aba "Checks" mostra o pipeline rodando.
5. Faça um commit que quebra um teste de propósito, veja o CI falhar e leia o log do erro na aba Actions. Depois corrija.
6. Adicione um segundo job `front` que roda `npm ci` e os testes do Angular em modo sem navegador gráfico (procure na documentação do Angular como rodar `ng test` em CI).
7. Em Settings → Branches do repositório, crie uma regra para a `main` exigindo que o CI passe antes do merge.
8. Faça o merge do PR.

**O que entregar:** PR do CI mesclado, com o pipeline verde.

**Como conferir:** um PR com teste quebrado fica bloqueado para merge.

---

## Sessão 35 · sex 5/2 · CI: cache, badge e imagem Docker

**Objetivo:** melhorar o pipeline e fazer ele publicar a imagem Docker da API.

**Conceitos**

- **Cache de dependências:** o `cache: gradle` do `setup-java` guarda as dependências entre execuções e deixa o CI mais rápido.
- **Artefatos:** arquivos que o pipeline guarda para você baixar, como o relatório do JaCoCo.
- **Badge:** a imagem "CI passing" no README mostra que o projeto está saudável.
- **GitHub Container Registry (GHCR):** registro de imagens do próprio GitHub, ligado ao repositório. O pipeline se autentica com o `GITHUB_TOKEN`, sem você criar senha.
- **Tags de imagem:** use o SHA do commit (único) e `latest` (a mais recente da `main`).
- **Por que publicar a imagem no CI:** a EC2 da sessão 40 é uma máquina pequena; construir o Java nela é lento. Ela só vai baixar a imagem pronta.

**Passo a passo**

1. Crie a branch `ci/imagem`.
2. Adicione um passo que guarda o relatório do JaCoCo com `actions/upload-artifact`.
3. Adicione o badge no topo do README (o GitHub gera o código em Actions → seu workflow → "Create status badge").
4. Crie um job `imagem` que roda só em push na `main` e depende do job `api` (`needs: api`). Ele deve:
   - fazer login no GHCR com `docker/login-action`, usando `registry: ghcr.io`, `username: ${{ github.actor }}` e `password: ${{ secrets.GITHUB_TOKEN }}`;
   - construir e publicar com `docker/build-push-action`, com as tags `ghcr.io/SEU-USUARIO/passeios-api:latest` e `:${{ github.sha }}`.
   - O job precisa da permissão `packages: write` (bloco `permissions:` no job).
5. Faça o merge e confira em "Packages", no seu perfil do GitHub, a imagem publicada.
6. Teste na sua máquina: `docker pull ghcr.io/SEU-USUARIO/passeios-api:latest`.
7. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** PR mesclado e a imagem publicada no GHCR.

**Como conferir:** cada merge na `main` gera uma imagem nova com o SHA do commit.

**Pausa:** 8 e 9/2 estão fora do plano (Carnaval).

---

## Sessão 36 · qua 10/2 · AWS: conta segura, IAM e alerta de custo

**Objetivo:** preparar a conta da AWS com segurança antes de criar qualquer recurso.

**Conceitos**

- **Computação em nuvem:** alugar servidores, armazenamento e serviços sob demanda, pagando pelo uso. Modelos: **IaaS** (você recebe a máquina, como a EC2), **PaaS** (você entrega o código, como o Elastic Beanstalk), **SaaS** (você usa o software pronto).
- **Regiões e zonas de disponibilidade:** a AWS tem regiões no mundo todo (São Paulo é `sa-east-1`); cada região tem várias zonas (data centers separados). Os preços variam por região.
- **Modelo de responsabilidade compartilhada:** a AWS cuida da segurança **da** nuvem (prédios, hardware); você cuida da segurança **na** nuvem (senhas, permissões, portas abertas).
- **Usuário root:** o e-mail que criou a conta. Tem poder total e não deve ser usado no dia a dia. Proteja com MFA e guarde.
- **IAM (Identity and Access Management):** cria usuários, grupos, **papéis (roles)** e **políticas** (o que cada um pode fazer). Princípio do **menor privilégio**: dê só a permissão necessária.
- **Nunca coloque chaves de acesso no código ou no Git.** Robôs varrem o GitHub atrás delas o tempo todo.
- **AWS Budgets:** manda um e-mail quando o gasto passa de um valor. É a sua rede de segurança.

**Passo a passo**

1. Crie a conta da AWS (ou entre na que já tem). Leia a página atual do Free Tier para saber o que é gratuito e por quanto tempo.
2. Ative o **MFA** no usuário root (com um app autenticador).
3. Em **Billing → Budgets**, crie um orçamento mensal baixo (por exemplo, US$ 5) com alerta por e-mail em 50% e 100%.
4. No **IAM Identity Center** (ou no IAM), crie um usuário administrador para você, com MFA, e passe a usar só ele.
5. Instale a **AWS CLI** e configure o acesso do seu usuário (`aws configure sso` se usou o Identity Center). Teste com `aws sts get-caller-identity`.
6. Escolha a região que vai usar em tudo (por exemplo, `sa-east-1`) e anote.

**O que entregar:** conta com MFA, alerta de orçamento ativo e CLI funcionando. Uma anotação sua explicando responsabilidade compartilhada e menor privilégio.

**Como conferir:** `aws sts get-caller-identity` mostra o seu usuário (e não o root), e o alerta de orçamento aparece em Budgets.

---

## Sessão 37 · qui 11/2 · S3: upload de fotos (parte 1)

**Objetivo:** criar um bucket e fazer a API enviar arquivos de foto para ele.

**Conceitos**

- **S3 (Simple Storage Service):** guarda arquivos (chamados **objetos**) em **buckets**. Cada objeto tem uma **chave** (o "caminho", como `passeios/3/foto-1.jpg`). É barato e praticamente ilimitado, ideal para imagens.
- **Bucket privado + URL pré-assinada:** o mais seguro é manter o bucket fechado ao público. Quando o front precisa mostrar a foto, a API gera uma **URL pré-assinada**, que dá acesso temporário (por exemplo, 1 hora) a um objeto específico.
- **AWS SDK for Java v2:** a biblioteca oficial. `S3Client` envia e apaga objetos; `S3Presigner` gera URLs pré-assinadas.
- **Credenciais sem chave no código:** o SDK procura as credenciais sozinho (cadeia de credenciais padrão): na sua máquina, usa o login da AWS CLI; na EC2, usa o papel IAM da máquina (sessão 39). O código não muda.
- **Upload multipart no Spring:** o endpoint recebe `@RequestParam("arquivo") MultipartFile arquivo`, com `consumes = MediaType.MULTIPART_FORM_DATA_VALUE`. Limite o tamanho com `spring.servlet.multipart.max-file-size=5MB`.

**Passo a passo**

1. Crie a branch `feat/upload-s3`.
2. No console da AWS, crie um bucket na sua região, com um nome único (por exemplo, `passeios-fotos-seunome`), deixando o **bloqueio de acesso público ligado**.
3. Pela CLI, teste: `aws s3 cp alguma-foto.jpg s3://SEU-BUCKET/teste.jpg` e `aws s3 ls s3://SEU-BUCKET`.
4. Adicione ao `build.gradle` o SDK da AWS para o S3 (`software.amazon.awssdk:s3`, de preferência pelo BOM `software.amazon.awssdk:bom`).
5. Crie uma migration `V3__foto_s3.sql` que adiciona a coluna `chave_s3 VARCHAR(500)` na tabela `foto` e deixa `url` aceitar nulo. Uma foto passa a ter **ou** uma URL externa **ou** uma chave no S3. Atualize a entidade.
6. Crie uma configuração com os beans `S3Client` e `S3Presigner` para a sua região, e as propriedades `app.s3.bucket` e `app.s3.regiao` no `application.properties`.
7. Crie o `ArmazenamentoFotosService` com o método `enviar(Long passeioId, MultipartFile arquivo)`: gere uma chave única (`passeios/{id}/{UUID}.jpg`), envie com `PutObjectRequest` (informando o `contentType`) e devolva a chave.

**O que entregar:** o envio para o S3 funcionando num teste manual (o endpoint fecha na próxima sessão).

**Como conferir:** depois de chamar o service, `aws s3 ls s3://SEU-BUCKET/passeios/ --recursive` mostra o arquivo.

---

## Sessão 38 · sex 12/2 · S3: upload de fotos (parte 2)

**Objetivo:** completar o upload com endpoint, URL pré-assinada e validação.

**Conceitos**

- **Validar arquivos:** aceite só imagens (`image/jpeg`, `image/png`, `image/webp`) e um tamanho máximo. Nunca confie no nome do arquivo enviado.
- **Consistência entre banco e S3:** se o upload deu certo e o banco falhou (ou o contrário), sobra lixo. Uma ordem simples: envie ao S3, salve no banco; se o banco falhar, apague o objeto do S3.
- **Apagar uma foto** agora também apaga o objeto no S3.

**Passo a passo**

1. Crie `POST /api/passeios/{id}/fotos/upload` (multipart) que recebe o arquivo, a legenda e a ordem, chama o service e salva a Foto com a `chave_s3`.
2. Valide o tipo e o tamanho; devolva 400 com `ProblemDetail` se não passar. Trate `MaxUploadSizeExceededException` no advice.
3. No DTO de resposta da foto, gere a URL: se a foto tem `chave_s3`, gere uma URL pré-assinada de 1 hora com o `S3Presigner`; se não, use a `url` externa. O front não precisa mudar.
4. No `DELETE` da foto, apague também o objeto do S3 quando houver `chave_s3`.
5. Teste no Swagger (ele mostra um botão para escolher o arquivo) e abra a URL devolvida no navegador.
6. Escreva um teste unitário do service de upload com o `S3Client` mockado (Mockito), conferindo a chave gerada e o tipo de conteúdo.
7. Abra o PR, leia o diff, faça o merge.
8. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** PR do upload no S3 mesclado.

**Como conferir:** a foto enviada aparece na tela de detalhe do Angular, e a URL pré-assinada para de funcionar depois do tempo de expiração.

---

## Sessão 39 · seg 15/2 · EC2: criar o servidor

**Objetivo:** criar uma máquina virtual na AWS, acessar por SSH e deixá-la pronta para rodar contêineres.

**Conceitos**

- **EC2 (Elastic Compute Cloud):** máquinas virtuais na AWS. Você escolhe a **AMI** (o sistema operacional, como Amazon Linux 2023), o **tipo de instância** (CPU e memória) e o disco.
- **Security Group:** o firewall da instância. Libere só o necessário: SSH (porta 22) **apenas do seu IP**, e a porta da API para todos.
- **Par de chaves (key pair):** o arquivo `.pem` que permite entrar por SSH. Guarde bem e nunca commite.
- **Papel IAM da instância (instance profile):** dá à EC2 permissões (como ler e gravar no seu bucket) sem chaves no servidor. O SDK usa sozinho.
- **IP público:** muda quando a instância é parada e ligada de novo. A AWS cobra pelos endereços IPv4 públicos, então não deixe IPs sobrando.

**Passo a passo**

1. No IAM, crie uma **política** que permite `s3:PutObject`, `s3:GetObject` e `s3:DeleteObject` só no seu bucket (`arn:aws:s3:::SEU-BUCKET/*`), e um **papel** para EC2 com essa política.
2. No console da EC2 (na sua região), lance uma instância:
   - AMI: Amazon Linux 2023.
   - Tipo: um pequeno coberto pelo seu nível gratuito ou créditos (confira na página do Free Tier).
   - Par de chaves: crie um novo e baixe o `.pem`.
   - Security Group: SSH do "My IP" e a porta 8080 de qualquer lugar.
   - Em "Advanced details", escolha o papel IAM criado no passo 1.
3. Entre: `chmod 400 sua-chave.pem` e `ssh -i sua-chave.pem ec2-user@IP-PUBLICO`.
4. Instale o Docker:
   ```
   sudo dnf install -y docker
   sudo systemctl enable --now docker
   sudo usermod -aG docker ec2-user
   ```
   Saia e entre de novo para a permissão valer. Instale o plugin do Docker Compose seguindo a documentação oficial do Docker para Linux.
5. Confira: `docker run --rm hello-world` e `docker compose version`.
6. Teste o papel IAM: instale a AWS CLI (já vem no Amazon Linux) e rode `aws s3 ls s3://SEU-BUCKET` sem configurar nada.

**O que entregar:** instância pronta, com Docker, Compose e acesso ao bucket pelo papel IAM.

**Como conferir:** o `aws s3 ls` funciona na EC2 sem nenhuma chave configurada.

---

## Sessão 40 · ter 16/2 · Publicar a API na EC2

**Objetivo:** colocar a API no ar, acessível pela internet.

**Conceitos**

- **Ambiente de produção x desenvolvimento:** em produção, senhas fortes, logs em nível `INFO`, nada de DevTools e Swagger aberto só se você quiser mostrar.
- **Perfis do Spring (`profiles`):** `application-prod.properties` com as configurações de produção, ativado por `SPRING_PROFILES_ACTIVE=prod`.
- **Imagem pronta do registro:** a EC2 baixa a imagem do GHCR (sessão 35) em vez de compilar.
- **Reinício automático:** `restart: unless-stopped` no Compose faz os contêineres voltarem se a máquina reiniciar.

**Passo a passo**

1. Na API, crie `application-prod.properties` com o bucket e a região, `logging.level.root=INFO` e o que mais for diferente da sua máquina. Abra um PR rápido e faça o merge, para o CI publicar a imagem nova.
2. Se o pacote do GHCR estiver privado, deixe-o público em "Package settings" ou faça `docker login ghcr.io` na EC2 com um token de leitura.
3. Na EC2, crie uma pasta `passeios` com um `compose.yaml` de produção: igual ao da sessão 33, mas com `image: ghcr.io/SEU-USUARIO/passeios-api:latest` no lugar de `build: .`, `SPRING_PROFILES_ACTIVE: prod` e `restart: unless-stopped` em todos os serviços.
4. Crie o `.env` na EC2 com uma senha forte e diferente da sua máquina.
5. Suba: `docker compose up -d` e acompanhe com `docker compose logs -f api`.
6. Do seu computador, acesse `http://IP-PUBLICO:8080/swagger-ui.html`.
7. Teste o fluxo completo: crie um passeio, envie uma foto (deve ir para o S3 pelo papel IAM) e abra o detalhe.
8. Para atualizar no futuro: `docker compose pull` e `docker compose up -d`.

**O que entregar:** a API no ar na EC2, com banco, MongoDB e upload funcionando.

**Como conferir:** o Swagger abre pelo IP público, e a foto enviada aparece no bucket.

---

## Sessão 41 · qua 17/2 · Logs, custos e a alternativa Elastic Beanstalk

**Objetivo:** saber observar a API no ar, controlar custos e conhecer a outra opção do plano.

**Conceitos**

- **Observabilidade básica:** logs (o que aconteceu), métricas (números como CPU e memória) e alertas.
- **CloudWatch:** o serviço de monitoramento da AWS. A EC2 já manda métricas básicas (CPU, rede). Logs dos contêineres podem ir para o CloudWatch Logs com o driver `awslogs` do Docker.
- **Spring Boot Actuator:** adiciona endpoints como `/actuator/health`, usado por balanceadores e plataformas para saber se a aplicação está viva.
- **Elastic Beanstalk:** um PaaS da AWS. Você envia a aplicação (um `.jar` ou uma configuração Docker) e ele cria e gerencia as máquinas, o balanceador e o monitoramento. Menos controle que a EC2 "na mão", mas menos trabalho. Bom saber que existe e quando usar.
- **Controle de custos:** parar a instância quando não estiver usando (o disco continua sendo cobrado, mas pouco), apagar o que não precisa e acompanhar o **Cost Explorer**.

**Passo a passo**

1. Adicione o Actuator à API, exponha só `health` (`management.endpoints.web.exposure.include=health`), publique e confira `http://IP-PUBLICO:8080/actuator/health`.
2. Na EC2, pratique os logs: `docker compose logs --since 1h api`, filtre com `grep`, ache um 404 que você mesmo provocou.
3. No console, abra as métricas da instância no CloudWatch e crie um alarme simples (por exemplo, CPU acima de 80% por 10 minutos).
4. Leia a página "What is AWS Elastic Beanstalk?" e escreva numa anotação: quando você usaria Beanstalk em vez de EC2 com Compose, e o contrário.
5. Abra o **Cost Explorer** e veja o que já foi gasto. Confira o seu alerta de orçamento.
6. Defina sua rotina de custos: depois de mostrar o projeto, **pare a instância** quando não estiver usando.

**O que entregar:** Actuator no ar, o alarme criado e a anotação comparando EC2 e Beanstalk.

**Como conferir:** `/actuator/health` responde `{"status":"UP"}`.

---

## Sessão 42 · qui 18/2 · AWS Cloud Practitioner: visão geral

**Objetivo:** organizar o que você aprendeu no bloco com o conteúdo da certificação de entrada da AWS. É o "se sobrar tempo" do plano: se alguma sessão anterior atrasou, use esta para terminá-la.

**Conceitos**

- **AWS Certified Cloud Practitioner** é a certificação básica: conceitos de nuvem, segurança, serviços principais e cobrança. Não exige programação. No currículo, mostra iniciativa e base em nuvem.
- **Os quatro domínios da prova** (confira a versão atual no guia oficial do exame): conceitos de nuvem; segurança e conformidade; tecnologia e serviços; cobrança, preços e suporte.
- **Serviços que você já usou e caem na prova:** EC2, S3, IAM, CloudWatch, Budgets, Elastic Beanstalk, regiões e zonas.

**Passo a passo**

1. Baixe o **guia oficial do exame** (Exam Guide) no site de certificações da AWS e leia a lista de tópicos.
2. Marque o que você já viu na prática neste bloco.
3. Faça o curso gratuito de preparação do **AWS Skill Builder** para o Cloud Practitioner, começando pelos tópicos que você ainda não viu (por exemplo, modelos de preço, planos de suporte, RDS, Lambda).
4. Faça as questões de exemplo oficiais e anote os erros.
5. Decida se vai marcar a prova e quando (fora deste plano).

**O que entregar:** o guia do exame com os tópicos marcados e uma lista do que falta estudar.

**Como conferir:** você acerta a maioria das questões de exemplo sobre os serviços que usou.

---

## Sessão 43 · sex 19/2 · Fechamento do bloco e PR

**Objetivo:** deixar o repositório refletindo tudo o que o bloco entregou.

**Passo a passo**

1. Atualize o README:
   - Badge do CI no topo.
   - Seção "Arquitetura" com um desenho simples: Angular → API (EC2, Docker) → PostgreSQL, MongoDB e S3.
   - Seção "Como rodar" com Docker Compose.
   - Seção "Deploy" explicando a EC2, o GHCR e o papel IAM, **sem** IPs, chaves ou senhas.
2. Confira que nada sensível foi commitado: procure por `.pem`, `.env`, chaves da AWS (`AKIA`) no histórico do Git. Se achar algo, troque a credencial na AWS imediatamente (apagar do Git não basta).
3. Crie a tag `v0.2` e uma release com as novidades (testes, front, MongoDB, Docker, CI, AWS).
4. Revise se a instância precisa ficar ligada. Se não, pare.
5. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** README atualizado e a release `v0.2`.

**Como conferir:** alguém que só leia o README entende como o sistema é montado e como rodar.

---
# Bloco 6: IA aplicada ao desenvolvimento (22/2 a 5/3)

**Meta do bloco:** usar Copilot ou Claude para entender código, gerar testes e refatorar. Colocar na API uma função que chama um modelo de IA com o Spring AI. Noções de RAG e agentes.

**Sessões:** 22, 23, 24, 25 e 26/2, e 1, 2, 3, 4 e 5/3.

**Duas metades:** as três primeiras sessões são sobre **usar IA como ferramenta de trabalho**; as outras são sobre **construir uma função com IA dentro da API**.

**Regra do bloco:** a IA é uma ajudante, não a autora. Todo código que ela sugerir passa pela mesma revisão de um PR: você lê, entende, testa e só então aceita. Em entrevista, você precisa explicar cada linha do seu projeto.

**Sobre custos:** chamar modelos de IA por API (OpenAI, Anthropic e outros) é pago por uso. Para estudar sem gastar, o **Ollama** roda modelos abertos no seu computador, de graça. O Spring AI troca de um para outro mudando a dependência e a configuração.

---

## Sessão 44 · seg 22/2 · IA para entender código

**Objetivo:** usar um assistente de IA para ler e entender código que você não escreveu.

**Conceitos**

- **Assistentes de código:** ferramentas como GitHub Copilot (dentro da IDE) e Claude (no chat ou no terminal) leem o código e respondem perguntas, explicam trechos e sugerem mudanças.
- **Contexto é tudo:** a resposta é tão boa quanto o que você mostra. Mande o trecho, o erro completo e diga o que você já tentou.
- **Alucinação:** o modelo pode inventar métodos, classes ou opções que não existem, com total confiança. Confira na documentação oficial tudo que parecer novo.
- **Privacidade:** não cole em ferramentas de IA código ou dados de empresa sem permissão. No seu projeto pessoal, sem problema.
- **Boas perguntas:** "Explique o que este método faz, linha a linha", "Desenhe o fluxo de um pedido por estas classes", "Que casos de borda este código não trata?".

**Passo a passo**

1. Escolha um projeto open source em Java que você não conhece (por exemplo, o **Spring PetClinic**, exemplo oficial do Spring) e clone.
2. Peça ao assistente um resumo da arquitetura e compare com o que você vê nas pastas.
3. Escolha uma funcionalidade (por exemplo, cadastrar um dono de pet) e peça o caminho completo do pedido, do controller ao banco. Siga o caminho na IDE e confira se a IA acertou.
4. Peça explicação de uma parte difícil (uma anotação que você não conhece, uma consulta JPA). Confira na documentação.
5. Anote pelo menos um erro ou invenção da IA, se aparecer.
6. Faça o mesmo com o seu próprio projeto: peça que ela aponte 3 pontos fracos da API de passeios e avalie se concorda.

**O que entregar:** uma anotação em `docs/ia.md` com o que funcionou, o que não funcionou e as perguntas que deram as melhores respostas.

**Como conferir:** você consegue explicar a funcionalidade do PetClinic que escolheu sem a ajuda da IA.

---

## Sessão 45 · ter 23/2 · IA para gerar testes

**Objetivo:** usar IA para acelerar a escrita de testes, sem perder a qualidade.

**Conceitos**

- **Onde a IA ajuda nos testes:** gerar a estrutura repetitiva (montagem de objetos, mocks), sugerir casos de borda que você esqueceu e converter testes de um estilo para outro.
- **Onde ela erra:** testes que passam sem testar nada (asserções fracas), testes que repetem a implementação em vez de conferir o comportamento e mocks de coisas que não precisam ser mockadas.
- **Teste de mutação:** uma forma de avaliar a qualidade dos testes: a ferramenta (como o **PIT**) muda o código de propósito e vê se algum teste falha. Se nenhum falha, o teste era fraco.

**Passo a passo**

1. Crie a branch `test/ia`.
2. Escolha uma classe com pouca cobertura no JaCoCo (talvez o service de upload ou o de histórico).
3. Peça à IA os testes, mostrando a classe e um teste seu como exemplo de estilo.
4. Revise cada teste gerado: ele confere o comportamento certo? A asserção é forte? Há caso de borda faltando? Corrija ou apague os fracos.
5. Pergunte à IA "que casos de borda este método tem?" e compare com os que você teria pensado.
6. (Opcional) Rode o PIT (`info.solidsoft.pitest` / `./gradlew pitest`) no pacote do passeio e veja que mutações sobreviveram. Escreva testes para matar 2 delas.
7. Abra o PR e, na descrição, diga quais testes vieram da IA e o que você mudou neles.

**O que entregar:** PR com os testes novos, revisados por você.

**Como conferir:** a cobertura da classe subiu, e cada teste falha se você quebrar o comportamento que ele confere.

---

## Sessão 46 · qua 24/2 · IA para refatorar

**Objetivo:** melhorar o código existente com ajuda da IA, com segurança.

**Conceitos**

- **Refatorar** é mudar a estrutura do código sem mudar o comportamento. A rede de segurança são os testes: eles devem continuar verdes antes e depois.
- **Code smells comuns:** métodos longos, nomes ruins, código repetido, classes com responsabilidades demais, muitos parâmetros.
- **Refatorações clássicas:** extrair método, renomear, extrair classe, trocar condicionais por polimorfismo, introduzir objeto de parâmetro.
- **Passos pequenos:** uma refatoração por commit, rodando os testes a cada passo. Se algo quebrar, você sabe exatamente o que foi.

**Passo a passo**

1. Crie a branch `refactor/ia`.
2. Rode `./gradlew check` e confirme que tudo está verde.
3. Peça à IA uma revisão do `PasseioService` e do `TratadorDeErros` apontando code smells.
4. Escolha 2 ou 3 sugestões que você concorda e aplique uma de cada vez, com commit e testes rodando a cada uma. Use as refatorações automáticas da IDE (Rename, Extract Method) sempre que possível.
5. Recuse pelo menos uma sugestão que você não acha boa e escreva por quê.
6. Peça à IA para revisar o seu PR como se fosse um colega (cole o diff) e compare com a sua própria revisão.
7. Abra o PR e leia o diff antes do merge.

**O que entregar:** PR de refatoração com os testes verdes.

**Como conferir:** o comportamento da API é o mesmo (todos os testes passam) e o código ficou mais fácil de ler.

---

## Sessão 47 · qui 25/2 · Como funciona um LLM e setup do Spring AI

**Objetivo:** entender o básico de modelos de linguagem e preparar o Spring AI no projeto.

**Conceitos**

- **LLM (Large Language Model):** um modelo treinado em muito texto que prevê a próxima parte de um texto. Ele não "sabe" coisas como um banco de dados; ele gera texto provável.
- **Tokens:** pedaços de palavras. Modelos são cobrados e limitados por tokens (de entrada e de saída).
- **Janela de contexto:** quanto texto o modelo consegue considerar de uma vez.
- **Prompt:** o texto que você manda. A **mensagem de sistema** define o papel e as regras; a **mensagem do usuário** traz o pedido.
- **Temperatura:** controla a variação das respostas. Baixa = mais previsível; alta = mais criativa.
- **Chave de API:** nunca no código. Sempre por variável de ambiente.
- **Spring AI:** o projeto do Spring para integrar IA. A peça central é o **`ChatClient`**, uma API fluente que funciona igual com vários provedores (OpenAI, Anthropic, Ollama e outros).
- **Versão:** use a versão do Spring AI compatível com o seu Spring Boot 4; confira a tabela de compatibilidade na página do projeto.

**Passo a passo**

1. Instale o **Ollama** e baixe um modelo pequeno: `ollama pull llama3.2` (ou outro modelo leve da biblioteca do Ollama). Teste no terminal: `ollama run llama3.2 "Explique o que é uma API REST em uma frase"`.
2. Crie a branch `feat/ia`.
3. Adicione ao `build.gradle` o BOM do Spring AI e o starter do Ollama (`spring-ai-starter-model-ollama`).
4. Configure:
   ```properties
   spring.ai.ollama.base-url=http://localhost:11434
   spring.ai.ollama.chat.options.model=llama3.2
   spring.ai.ollama.chat.options.temperature=0.3
   ```
5. Suba a aplicação e confirme que nenhum erro de configuração aparece.
6. (Opcional) Se tiver uma chave de um provedor pago, troque o starter e a configuração para ele e compare a qualidade. Defina um limite de gasto na conta do provedor antes.

**O que entregar:** o projeto subindo com o Spring AI configurado.

**Como conferir:** o modelo responde no terminal pelo Ollama, e a aplicação sobe sem erro com as novas dependências.

---

## Sessão 48 · sex 26/2 · Primeiro endpoint com Spring AI

**Objetivo:** fazer a API chamar um modelo de IA.

**Conceitos**

- **`ChatClient.Builder`** é injetado pelo Spring; você monta um `ChatClient` com uma mensagem de sistema padrão.
- **Chamada básica:**
  ```java
  String resposta = chatClient.prompt()
      .user("Sugira um título curto para um passeio em Maragogi")
      .call()
      .content();
  ```
- **Mensagem de sistema** define o comportamento: "Você é um redator de uma agência de turismo em Alagoas. Responda em português, em no máximo 2 frases."
- **Latência:** uma chamada a um LLM pode levar segundos. Não ponha IA no caminho de endpoints que precisam ser rápidos.

**Passo a passo**

1. Crie um `IaConfig` que monta o `ChatClient` com a mensagem de sistema padrão.
2. Crie o `AssistenteService` com um método `sugerirTitulos(String destino)` que pede 3 títulos de passeio para o destino.
3. Crie `GET /api/ia/titulos?destino=Maragogi` que devolve o texto da resposta.
4. Teste no Swagger com vários destinos e anote o tempo de resposta.
5. Mude a mensagem de sistema e a temperatura e compare as respostas.
6. Commit na branch (o PR fecha mais adiante no bloco).
7. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** o endpoint respondendo com sugestões do modelo.

**Como conferir:** as respostas vêm em português e seguem as regras da mensagem de sistema.

---

## Sessão 49 · seg 1/3 · Saída estruturada: gerar descrição de passeio

**Objetivo:** fazer a IA devolver dados no formato que o código precisa, e não só texto solto.

**Conceitos**

- **Saída estruturada:** em vez de texto livre, o Spring AI pede ao modelo um JSON no formato de uma classe e converte para você: `.call().entity(DescricaoGerada.class)`.
- **Prompt com dados do sistema:** você monta o prompt com informações reais do passeio (título, destino, legendas das fotos) para a IA não inventar.
- **Templates de prompt:** o `.user(u -> u.text("... {destino} ...").param("destino", d))` separa o texto fixo dos dados.
- **Revisão humana:** conteúdo gerado deve ser uma **sugestão**. A API devolve o texto, e quem usa decide se salva.

**Passo a passo**

1. Crie o record `DescricaoGerada(String descricao, List<String> destaques)`.
2. No `AssistenteService`, crie `gerarDescricao(Long passeioId)`: carregue o passeio e as fotos, monte o prompt com os dados reais e peça uma descrição de até 500 caracteres e 3 destaques.
   ```java
   return chatClient.prompt()
       .user(u -> u.text("""
           Escreva uma descrição de até 500 caracteres e 3 destaques para este passeio.
           Use só as informações abaixo, sem inventar preços ou horários.
           Título: {titulo}
           Destino: {destino}
           Fotos: {legendas}
           """)
           .param("titulo", p.getTitulo())
           .param("destino", p.getDestino())
           .param("legendas", legendas))
       .call()
       .entity(DescricaoGerada.class);
   ```
3. Crie `POST /api/passeios/{id}/descricao-sugerida` que devolve o `DescricaoGerada` (sem salvar).
4. Teste com vários passeios. Confira se a IA respeitou o limite e não inventou informações.
5. Ajuste o prompt até as respostas ficarem consistentes. Anote as versões do prompt e o que mudou.

**O que entregar:** o endpoint de descrição sugerida funcionando.

**Como conferir:** a resposta é um JSON válido com `descricao` e `destaques`, sempre no mesmo formato.

---

## Sessão 50 · ter 2/3 · Testes, erros e custos da função de IA

**Objetivo:** deixar a função de IA tão confiável quanto o resto da API.

**Conceitos**

- **Testar código que chama IA:** nos testes unitários, **não** chame o modelo de verdade (é lento, pago e a resposta varia). Mocke o `ChatClient` ou isole a chamada num componente pequeno que você mocka.
- **Falhas a tratar:** o modelo fora do ar, demora demais (timeout), devolve JSON inválido ou fora do formato. A API deve responder com um erro claro (por exemplo, 503 com `ProblemDetail`) e não um 500 genérico.
- **Custos e abuso:** um endpoint de IA aberto pode ser usado à exaustão por qualquer um. Em produção: autenticação, limite de pedidos por usuário (rate limiting) e limite de tokens na resposta.
- **Validar a saída:** confira o tamanho da descrição e a quantidade de destaques antes de devolver.

**Passo a passo**

1. Isole a chamada ao modelo numa interface (por exemplo, `GeradorDeTexto`) com uma implementação que usa o `ChatClient`. O `AssistenteService` depende da interface.
2. Escreva testes unitários do `AssistenteService` com a interface mockada: caminho feliz, resposta fora do limite de tamanho e exceção do modelo.
3. No `TratadorDeErros`, trate as exceções da chamada de IA devolvendo 503 com uma mensagem clara.
4. Configure um timeout para as chamadas (procure as opções de timeout do cliente HTTP na documentação do Spring AI para o seu provedor).
5. Desligue o Ollama e confira o 503.
6. Escreva no README uma seção "Função de IA" explicando o que ela faz, que é uma sugestão e os cuidados (custo, revisão humana).

**O que entregar:** testes e tratamento de erro da função de IA.

**Como conferir:** com o Ollama desligado, a API devolve 503 com `ProblemDetail`, e `./gradlew check` passa sem precisar do modelo rodando.

---

## Sessão 51 · qua 3/3 · Noções de RAG

**Objetivo:** entender RAG e montar um exemplo pequeno com os passeios.

**Conceitos**

- **O problema:** o modelo não conhece os seus dados (os passeios da agência). Colocar tudo no prompt não cabe e custa caro.
- **RAG (Retrieval-Augmented Generation):** primeiro você **busca** os trechos relevantes nos seus dados, depois **gera** a resposta com o modelo usando só esses trechos. Assim a resposta se baseia em dados reais e atualizados.
- **Embeddings:** uma lista de números que representa o significado de um texto. Textos parecidos têm embeddings próximos. Um modelo de embeddings gera esses números.
- **Banco vetorial:** guarda os embeddings e acha os mais próximos de uma pergunta (busca por similaridade). O **PGvector** é uma extensão do PostgreSQL que faz isso, e o Spring AI tem suporte a ele.
- **Fluxo do RAG:**
  1. **Indexar:** transformar cada passeio em texto, gerar o embedding e guardar.
  2. **Perguntar:** gerar o embedding da pergunta e buscar os passeios mais próximos.
  3. **Responder:** mandar ao modelo a pergunta e os passeios encontrados, com a regra "responda só com base nestes dados".

**Passo a passo**

1. Baixe um modelo de embeddings no Ollama: `ollama pull nomic-embed-text`.
2. Num ambiente de estudo (pode ser uma branch `estudo/rag`), troque a imagem do PostgreSQL do Compose por uma com PGvector (`pgvector/pgvector:pg17`).
3. Adicione o starter do vector store PGvector do Spring AI e configure o modelo de embeddings do Ollama, seguindo a documentação do Spring AI.
4. Crie um método que indexa os passeios: para cada um, um `Document` com o texto "título, destino, descrição" e o id do passeio nos metadados, e `vectorStore.add(documentos)`.
5. Crie `GET /api/ia/perguntar?q=...` que:
   - busca os 3 passeios mais parecidos com `vectorStore.similaritySearch(...)`;
   - monta o prompt com esses passeios e a pergunta;
   - pede ao modelo uma resposta baseada só nesses dados.
6. Teste com perguntas como "Qual passeio é bom para quem gosta de piscinas naturais?" e confira se os passeios citados existem.

**O que entregar:** o exemplo de RAG funcionando na branch de estudo e uma anotação explicando o fluxo com suas palavras.

**Como conferir:** a resposta cita só passeios que existem no banco, e muda quando você cadastra um passeio novo e indexa de novo.

---

## Sessão 52 · qui 4/3 · Noções de agentes e tool calling

**Objetivo:** entender o que é um agente de IA e dar ao modelo uma ferramenta da sua API.

**Conceitos**

- **Tool calling (chamada de ferramentas):** você descreve funções que o modelo pode pedir para executar. O modelo não roda nada sozinho: ele responde "quero chamar a ferramenta X com estes argumentos", o Spring AI executa o seu método e devolve o resultado ao modelo, que então escreve a resposta.
- **No Spring AI:** um método com `@Tool(description = "...")` numa classe sua, passada na chamada com `.tools(objeto)`. A descrição é o que o modelo lê para decidir quando usar.
- **Agente:** um sistema em que o modelo decide, em vários passos, quais ferramentas usar para cumprir um objetivo (buscar, calcular, consultar de novo). É tool calling em laço, com um objetivo.
- **Riscos:** um agente que pode **mudar** dados (apagar, pagar, enviar) precisa de limites e de confirmação humana. Comece com ferramentas só de leitura.
- **MCP (Model Context Protocol):** um padrão aberto para expor ferramentas e dados a assistentes de IA. Vale saber o nome, porque aparece cada vez mais em vagas.
- **Modelos e ferramentas:** nem todo modelo local sabe usar ferramentas. Na biblioteca do Ollama, escolha um que diga suportar "tools".

**Passo a passo**

1. Crie uma classe `FerramentasPasseio` com dois métodos de leitura:
   ```java
   @Tool(description = "Lista passeios realizados num destino, com título, data e preço")
   List<PasseioResponse> passeiosPorDestino(String destino) { ... }

   @Tool(description = "Devolve o preço médio dos passeios de um destino")
   BigDecimal precoMedio(String destino) { ... }
   ```
2. Crie `GET /api/ia/assistente?q=...` que chama o `ChatClient` com `.tools(new FerramentasPasseio(...))`.
3. Teste perguntas que exigem as ferramentas: "Quanto custa em média um passeio em Maragogi?". Ative o log de debug do Spring AI para ver as chamadas de ferramenta acontecendo.
4. Faça uma pergunta que exige as duas ferramentas e observe a ordem das chamadas.
5. Escreva em `docs/ia.md` a diferença entre RAG e tool calling, e por que você não daria ao modelo uma ferramenta de apagar passeios sem confirmação.

**O que entregar:** o assistente com ferramentas funcionando e a anotação.

**Como conferir:** o log mostra o modelo chamando os seus métodos, e a resposta usa os valores reais do banco.

---

## Sessão 53 · sex 5/3 · Fechamento do bloco e PR

**Objetivo:** juntar a função de IA no projeto principal, com documentação.

**Passo a passo**

1. Decida o que entra na `main`: a descrição sugerida (sessões 48 a 50) e o assistente com ferramentas (sessão 52) entram; o RAG pode ficar na branch de estudo, documentado no README como experimento.
2. Garanta que a função de IA é opcional: se o Ollama não estiver configurado, o resto da API funciona normalmente.
3. Documente os endpoints de IA no Swagger.
4. Atualize o README com a seção de IA: o que faz, como rodar com o Ollama, os cuidados.
5. Abra o PR, leia o diff, faça o merge e crie a tag `v0.3`.
6. **Últimos 30 minutos:** rotina de vagas de sexta.

**O que entregar:** PR de IA mesclado e a release `v0.3`.

**Como conferir:** `docker compose up` com o README sobe tudo, e a API funciona mesmo sem o modelo de IA.

---
# Bloco 7: Revisão de código e portfólio (8/3 a 12/3)

**Meta do bloco:** revisar pull requests de projetos open source, arrumar o README do projeto, atualizar currículo e LinkedIn, e fazer uma rodada de candidaturas com o filtro: Java ou Spring Boot, júnior ou estágio, remoto, aceita graduação em andamento.

**Sessões:** 8, 9, 10, 11 e 12/3.

---

## Sessão 54 · seg 8/3 · Revisão de PRs open source (parte 1)

**Objetivo:** aprender a revisar código de outras pessoas num projeto real.

**Conceitos**

- **Por que revisar código alheio:** é o que um dev faz todo dia em equipe. Ler código bem escrito (e mal escrito) acelera o seu aprendizado, e comentários construtivos mostram maturidade.
- **Como escolher um projeto:** em Java, mantido ativamente, com documentação de contribuição. Exemplos: Spring PetClinic, projetos do ecossistema Spring, bibliotecas Java que você usou (AssertJ, Testcontainers). Procure issues com o rótulo "good first issue".
- **Arquivos para ler primeiro:** `README`, `CONTRIBUTING.md` (como contribuir), `CODE_OF_CONDUCT.md` (regras de convivência).
- **O que olhar num PR:**
  - O PR faz o que diz a descrição?
  - Tem testes para o que mudou?
  - Os nomes são claros? Há código repetido?
  - Casos de borda e erros estão tratados?
  - A mudança segue o estilo do resto do projeto?
- **Como comentar:** seja gentil e específico. Pergunte em vez de mandar ("O que acontece aqui se a lista vier vazia?"). Diferencie o que é obrigatório do que é sugestão ("sugestão, não bloqueia: ...").

**Passo a passo**

1. Escolha 2 projetos Java ativos e leia o `CONTRIBUTING.md` de cada um.
2. Clone um deles e faça o projeto compilar e os testes rodarem na sua máquina.
3. Abra 3 PRs recentes (abertos ou já fechados) e leia o diff e a conversa. Repare como os mantenedores revisam.
4. Escolha um PR aberto e faça a sua revisão **no seu caderno** primeiro, com a lista de pontos acima.
5. Compare a sua revisão com os comentários que os mantenedores fizeram.

**O que entregar:** anotações das 3 revisões, com o que você aprendeu de cada uma.

**Como conferir:** você encontrou pelo menos um ponto que um mantenedor também apontou.

---

## Sessão 55 · ter 9/3 · Revisão de PRs open source (parte 2)

**Objetivo:** participar de verdade: um comentário útil num PR ou uma contribuição pequena.

**Passo a passo**

1. Volte ao projeto de ontem e escolha **uma** destas opções:
   - Deixar um comentário de revisão construtivo num PR aberto (uma pergunta útil, um caso de teste faltando, um erro de documentação).
   - Reproduzir um bug relatado numa issue e comentar o passo a passo de como reproduzir.
   - Corrigir algo pequeno (documentação, um teste, um "good first issue") e abrir um PR seguindo o `CONTRIBUTING.md`.
2. Antes de abrir um PR, leia se o projeto pede para comentar na issue primeiro ou assinar algum termo de contribuição; siga o que o projeto pede.
3. Mantenha a contribuição pequena e bem descrita.
4. Acompanhe as respostas nos dias seguintes e responda com educação.

**O que entregar:** o link do seu comentário ou PR num projeto open source (guarde para o currículo e o LinkedIn).

**Como conferir:** a sua participação está pública, com o seu usuário do GitHub.

---

## Sessão 56 · qua 10/3 · README final do projeto

**Objetivo:** deixar a página do repositório pronta para recrutadores.

**Conceitos**

- **Quem lê:** recrutadores (30 segundos, querem saber o que é e o que foi usado) e devs da entrevista técnica (querem ver decisões e qualidade).
- **O que impressiona:** um projeto que roda com um comando, tem testes e CI verde, explica as decisões e mostra a tela.

**Passo a passo**

1. Reescreva o topo do README:
   - Nome e uma frase do que o sistema faz.
   - Badges (CI, versão do Java).
   - Um print ou GIF da tela em Angular.
2. Seções seguintes:
   - **Funcionalidades:** lista curta.
   - **Tecnologias:** agrupadas (back-end, front-end, dados, infraestrutura, IA, testes).
   - **Arquitetura:** o desenho da sessão 43, atualizado.
   - **Como rodar:** `docker compose up` e o que precisa no `.env`.
   - **Testes:** como rodar e o que cobrem (unitários, integração, front).
   - **Decisões técnicas:** 4 ou 5 decisões com o porquê (BigDecimal, ProblemDetail, Flyway, PostgreSQL + MongoDB, URL pré-assinada no S3, IA como sugestão).
   - **Próximos passos:** o que você faria com mais tempo (autenticação, cache, etc.).
3. Escreva a seção "Sobre o projeto" em inglês também (ou um `README.en.md`): muitas vagas remotas valorizam o inglês, que você já tem.
4. Fixe o repositório no seu perfil do GitHub e escreva um README de perfil (repositório com o seu nome de usuário) com uma apresentação curta.
5. Crie a release `v1.0`.

**O que entregar:** README final e a release `v1.0`.

**Como conferir:** peça a alguém (ou leia em voz alta) e veja se dá para entender o projeto em 1 minuto.

---

## Sessão 57 · qui 11/3 · Currículo e LinkedIn

**Objetivo:** atualizar o currículo e o LinkedIn com tudo o que você construiu.

**Conceitos**

- **Currículo para dev júnior em transição:** 1 página. Resumo curto, habilidades técnicas, projeto em destaque, experiência e formação. A sua experiência em QA, testes automatizados e CI/CD é um diferencial: mostre como ela se soma ao desenvolvimento.
- **Projeto como experiência:** descreva a API de passeios com verbos de ação e resultados: "Desenvolvi uma API REST com Spring Boot e PostgreSQL, com testes unitários e de integração (JUnit 5, Mockito, Testcontainers), CI no GitHub Actions e deploy na AWS com Docker".
- **LinkedIn:** título (headline) com o que você busca ("Desenvolvedor Java | Spring Boot | Angular | Testes automatizados"), seção "Sobre" com 3 parágrafos curtos, o projeto em "Projetos" ou "Em destaque", e as habilidades certas.
- **Open to work:** pode ser visível para todos ou só para recrutadores.

**Passo a passo**

1. Atualize o currículo:
   - Resumo de 3 linhas.
   - Habilidades na ordem das vagas que você mais viu na sua planilha.
   - Projeto em destaque com 4 ou 5 linhas e o link do GitHub.
   - A contribuição open source da sessão 55, se houver.
   - Formação: Engenharia de Software (em andamento).
2. Faça uma versão em inglês do currículo.
3. Atualize o LinkedIn: título, "Sobre", projeto em destaque, habilidades, e ative "Open to work".
4. Escreva um post curto no LinkedIn contando o que você construiu nesses 3 meses, com o print da tela e o link do repositório. Publique quando se sentir à vontade.

**O que entregar:** currículo em português e inglês e o LinkedIn atualizado.

**Como conferir:** o currículo cabe em uma página e cada tecnologia citada aparece no seu GitHub.

---

## Sessão 58 · sex 12/3 · Rodada de candidaturas

**Objetivo:** fechar o plano com uma rodada séria de candidaturas.

**Passo a passo**

1. Busque vagas com o filtro: **Java ou Spring Boot, júnior ou estágio, remoto, aceita graduação em andamento**. Use os sites que deram mais resultado na sua planilha.
2. Separe as 5 a 10 vagas que mais combinam.
3. Para cada uma, ajuste o resumo do currículo com as palavras da vaga e escreva 3 ou 4 linhas de mensagem ligando o seu projeto aos requisitos.
4. Candidate-se e registre tudo na planilha.
5. Reveja a vaga da BairesDev (abaixo) e as que você anotou nas sextas.
6. Escreva o seu plano para depois de 12/3: o que estudar a seguir (as lacunas que as vagas mais pediram), como manter o ritmo e quando revisar a planilha.

**O que entregar:** candidaturas enviadas e o plano para as próximas semanas.

**Como conferir:** a planilha tem todas as candidaturas com data e status.

---

## Outra vaga para acompanhar

**BairesDev, Java Spring Boot Junior**, 100% remota. Pede 1 ano de Java com Spring e inglês avançado. Na data do plano, a página não dizia se a vaga ainda estava aberta. O link está no e-mail do plano, de 14/12.

## Decisão em aberto

**O que acontece com as fotos quando um passeio é apagado** (PR 5, 23/12): apagar junto ou bloquear o DELETE com 409. Veja a tabela na sessão 7.
