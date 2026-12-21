
# EstudoJava

Repositório de estudos de **Java 17 e Spring Boot**. Começo com exercícios da Maratona Java do DevDojo e aplico os conceitos em um catálogo musical. No exercício final, crio uma API de empréstimos para testar se consigo usar os mesmos conceitos em outro contexto.

## Sumário

1. [Roteiro de estudos](#roteiro-de-estudos)
   - [Java e DevDojo](#java-e-devdojo)
   - [Spring Boot](#spring-boot)
2. [Ferramentas e tecnologias](#ferramentas-e-tecnologias)
3. [Organização do repositório](#organização-do-repositório)
   - [Arquitetura das pastas](#arquitetura-das-pastas)
   - [Módulos de Java](#módulos-de-java)
   - [Projetos Spring](#projetos-spring)
     - [Estrutura do catálogo musical](#estrutura-do-catálogo-musical)
4. [Como executar](#como-executar)
5. [Branches, commits e pull requests](#branches-commits-e-pull-requests)
6. [Materiais de estudo](#materiais-de-estudo)

## Roteiro de estudos

O roteiro indica o que pretendo estudar e entregar. O código publicado em cada branch e as [pull requests](https://github.com/GustavoKomatsuO/EstudoJava/pulls?q=is%3Apr) registram o progresso. D01 a D13 identificam os dias de estudo. Os números das aulas seguem o índice original de cada curso.

### Java e DevDojo

A revisão inicial passa por tipos primitivos, operadores, condicionais, laços, arrays, classes, métodos, encapsulamento e construtores. O intensivo começa na aula 62 e reúne 122 aulas selecionadas.

| Dia | Aulas do DevDojo | Conteúdo | Prática e entrega |
| --- | --- | --- | --- |
| D01 | 62–79 | `static`, associação, herança, sobrescrita e `final` | Modelar artista, álbum e faixa. Explicar quando usar composição. |
| D02 | 80–97 | Enum, abstração, interfaces, polimorfismo e exceções | Trocar o player por uma implementação de teste sem alterar o serviço. |
| D03 | 98–109, 111, 119, 121–123 | Exceções, wrappers, strings e datas | Tratar entradas inválidas e calcular a validade de um código temporário. |
| D04 | 138, 144–147, 161–173 | Arquivos, igualdade, Big-O, listas e ordenação | Ler um catálogo local e distinguir faixas de mesmo título por ID. |
| D05 | 174–188, 193–194 | Set, Map, Queue, generics e comportamentos parametrizados | Buscar por ID e preservar a ordem da fila de reprodução. |
| D06 | 195–210, 213–215 | Lambdas, referências de método, Optional e streams | Filtrar, agrupar por artista e calcular a duração de uma playlist. |
| D07 | 246–249, 251–256, 268, 274, 280–281, 283 | Builder, Factory, Singleton, DTO, Docker, Maven, JDBC, transações, JUnit e records | Persistir uma faixa, demonstrar rollback e testar as regras. |

### Spring Boot

O projeto `catalogo-musical` cresce de D08 a D12. Em D13, o projeto `biblioteca` começa em uma base vazia. As pastas abaixo serão criadas durante as aulas.

| Dia | Tema | Prática e entrega |
| --- | --- | --- |
| D08 | Spring Boot, injeção de dependências, REST, JPA, Hibernate, MySQL e Flyway | Criar o CRUD de artistas e faixas com DTO, paginação, validação, tratamento de erros, transações e contrato OpenAPI. |
| D09 | Spring Security, BCrypt, JWT, sessões e JavaMailSender | Testar cadastro, confirmação por e-mail, recuperação de senha, rotação de token, logout e permissões. |
| D10 | MVC, Thymeleaf, CSRF, upload, armazenamento e HTTP Range | Renderizar o catálogo e proteger a playlist. Buscar um trecho de áudio e simular a retomada de um download offline. |
| D11 | Spring WebSocket, STOMP, chat e Jam | Restringir conversas aos participantes, sincronizar os players e testar reconexão e comandos repetidos. |
| D12 | Testes, desempenho, integração contínua e Azure | Medir consultas, reproduzir uma falha no build e planejar monitoramento, carga e recuperação. |
| D13 | Avaliação independente | Criar uma API de empréstimos com persistência, autorização, teste negativo e instruções para execução. |

## Ferramentas e tecnologias

| Área | Ferramentas previstas | Aplicação |
| --- | --- | --- |
| Desenvolvimento | JDK 17, IntelliJ IDEA, Git e GitHub | Compilar, depurar e acompanhar uma aula por commit. |
| Build e ambiente | Maven, Maven Wrapper e Docker | Reproduzir o build e iniciar serviços locais. |
| Dados | MySQL, MySQL Workbench, JDBC, Spring Data JPA, Hibernate e Flyway | Consultar e persistir dados e versionar o esquema. |
| API e web | Spring Boot 3.5.16, Spring MVC, Bean Validation, Thymeleaf e springdoc OpenAPI | Implementar rotas, formulários, páginas e documentação da API. |
| Identidade e e-mail | Spring Security, BCrypt, JWT, JavaMailSender e Mailpit | Controlar o acesso e testar e-mails em ambiente local. |
| Tempo real | Spring WebSocket e STOMP | Trocar mensagens e comandos da Jam. O player busca o áudio por HTTP. |
| Qualidade | JUnit, Mockito, MockMvc, Testcontainers, GitHub Actions e k6 | Testar regras, rotas, integração com MySQL e carga local. |
| Operação | Actuator, Azure Container Apps, Container Registry e Blob Storage | Estudar métricas, implantação e armazenamento. É possível usar arquivos locais durante as aulas. |

## Organização do repositório

### Arquitetura das pastas

A árvore mostra a estrutura prevista ao longo das aulas. O README e o modelo de PR já estão em `develop`. Os módulos do DevDojo aparecem conforme os exercícios são publicados, e os projetos Spring começam no dia D08.

```text
EstudoJava/
├── .github/
│   └── pull_request_template.md
├── src/
│   └── modulos/                       # D01 a D07 · Java puro
│       ├── m01_TiposPrimitivos/
│       │   ├── TiposPrimitivos.java
│       │   └── Casting.java
│       ├── m02_Operadores/
│       ├── …
│       └── m35_Records/
├── spring/
│   ├── catalogo-musical/              # D08 a D12 · API e player
│   └── biblioteca/                   # D13 · avaliação independente
├── docs/
│   ├── anotacoes/
│   ├── imagens/
│   └── api/
├── .gitignore
└── README.md
```

### Módulos de Java

As pastas seguem a numeração dos módulos. Cada exercício simples pode ter seu próprio método `main`.

| Branch | Diretório de referência | Aulas |
| --- | --- | --- |
| `01-tipos-primitivos` | `src/modulos/m01_TiposPrimitivos/` | 10 a 14 |
| `02-operadores` | `src/modulos/m02_Operadores/` | 15 a 19 |

### Projetos Spring

A pasta `spring/` ficará ao lado de `src/`. Cada aplicação terá seu próprio `pom.xml`, Maven Wrapper e diretório de testes. O código de produção do [streaming da equipe](https://github.com/KusKusDosKlan/streaming_de_musica) continua no repositório do grupo.

| Caminho planejado | Responsabilidade |
| --- | --- |
| `spring/catalogo-musical/` | Aplicação principal das aulas de Spring. |
| `spring/biblioteca/` | Avaliação final independente, com banco de teste separado. |
| `docs/` | Contratos HTTP, decisões e instruções de execução. |

No catálogo, o pacote raiz será `br.com.estudojava.catalogo`. Cada funcionalidade concentra suas próprias classes. Por exemplo, a requisição para cadastrar uma faixa passa por `FaixaController`, `FaixaService` e `FaixaRepository`.

#### Estrutura do catálogo musical

A árvore detalha o pacote `faixa` como exemplo. Os demais pacotes seguem a mesma organização quando precisam dessas classes.

```text
spring/catalogo-musical/
├── .mvn/
│   └── wrapper/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── src/
    ├── main/
    │   ├── java/br/com/estudojava/catalogo/
    │   │   ├── CatalogoApplication.java
    │   │   ├── artista/
    │   │   ├── album/
    │   │   ├── faixa/
    │   │   │   ├── Faixa.java
    │   │   │   ├── FaixaController.java
    │   │   │   ├── FaixaService.java
    │   │   │   ├── FaixaRepository.java
    │   │   │   ├── dto/
    │   │   │   │   ├── FaixaRequest.java
    │   │   │   │   └── FaixaResponse.java
    │   │   │   └── exception/
    │   │   │       └── FaixaNaoEncontradaException.java
    │   │   ├── playlist/
    │   │   ├── conta/
    │   │   ├── seguranca/
    │   │   ├── email/
    │   │   ├── audio/
    │   │   ├── chat/
    │   │   ├── jam/
    │   │   └── config/
    │   └── resources/
    │       ├── application.yml
    │       ├── db/migration/          # Flyway
    │       ├── templates/             # Thymeleaf
    │       └── static/                # CSS e JavaScript
    └── test/
        └── java/br/com/estudojava/catalogo/
            └── faixa/
                ├── FaixaControllerTest.java
                ├── FaixaServiceTest.java
                └── FaixaRepositoryTest.java
```

O projeto `spring/biblioteca/` terá a mesma estrutura Maven, com a classe `BibliotecaApplication` no pacote `br.com.estudojava.biblioteca`, os pacotes `livro` e `emprestimo` e suas próprias migrações e testes.

| Caminho dentro de `spring/catalogo-musical/` | O que guardar |
| --- | --- |
| `src/main/java/br/com/estudojava/catalogo/` | Classe `CatalogoApplication` e pacotes `artista`, `album`, `faixa`, `playlist`, `conta`, `seguranca`, `email`, `audio`, `chat`, `jam` e `config`. |
| `src/main/resources/db/migration/` | Migrações SQL do Flyway. |
| `src/main/resources/templates/` e `static/` | Páginas Thymeleaf, estilos e JavaScript do player. |
| `src/main/resources/application.yml` | Configurações por perfil e referências a variáveis de ambiente. |
| `src/test/java/br/com/estudojava/catalogo/` | Testes organizados pelos mesmos pacotes da aplicação. |

## Como executar

Para baixar o repositório e conferir os módulos integrados, use o terminal.

```bash
git clone https://github.com/GustavoKomatsuO/EstudoJava.git
cd EstudoJava
git switch develop
```

**Java puro.** Abra a raiz no IntelliJ IDEA, selecione o JDK 17 e marque `src` como **Sources Root** se necessário. Na branch que contém o exercício, abra a classe com `main` e use **Run**.

**Spring Boot.** Quando o projeto estiver publicado, abra o `pom.xml` da aplicação no IntelliJ. Configure o banco local de acordo com o perfil de estudo. No Git Bash, a partir da raiz, execute os comandos abaixo.

```bash
cd spring/catalogo-musical
./mvnw test
./mvnw spring-boot:run
```

No PowerShell, use `.\\mvnw.cmd` no lugar de `./mvnw`. Mantenha senhas, tokens, arquivos de áudio e configurações privadas fora do Git.

## Branches, commits e pull requests

1. Parto de `develop` e abro uma branch numerada por módulo. Exemplos de Spring seguem o mesmo padrão, como `36-spring-fundamentos` e `37-spring-seguranca`.
2. Faço um commit por aula. O título identifica a aula. Quando uma decisão precisa de contexto, uso o corpo do commit.
3. Ao concluir o módulo, abro uma PR para `develop` com o [modelo de estudo](.github/pull_request_template.md).
4. Preservo os commits individuais ao integrar a PR. A `main` reúne os módulos consolidados.

Exemplos de títulos de commit, um para cada etapa.

```text
Aula 12 - Tipos primitivos pt 03 - casting
Spring Boot - Aula 01 - criação do projeto e injeção de dependências
```

## Materiais de estudo

- [DevDojo — Maratona Java](https://www.youtube.com/playlist?list=PL62G310vn6nFIsOCC0H-C2infYgwm8SWW) e [índice de aulas](https://github.com/devdojobr/maratona-java-virado-no-jiraya#readme)
- [Michelli Brito — Spring Boot 3](https://www.youtube.com/watch?v=wlYvA2b1BWI)
- [Giuliana Bezerra — Spring Security e JWT](https://www.youtube.com/watch?v=kEJ8a1w4a2Q)
- [Michelli Brito — envio de e-mail](https://www.youtube.com/watch?v=ZnECi2gatMs&t=5654s) e [Amigoscode — confirmação da conta](https://www.youtube.com/watch?v=QwQuro7ekvc&t=3799s)
- [Matheus Leandro Ferreira — WebSocket e STOMP](https://www.youtube.com/watch?v=NScLI1keO-0) e [Ali Bouali — chat individual](https://www.youtube.com/watch?v=7T-HnTE6v64&t=203s)
