# Maratona Java — DevDojo

Aqui registro meus exemplos e exercícios da [Maratona Java Virado no Jiraya](https://www.youtube.com/playlist?list=PL62G310vn6nFIsOCC0H-C2infYgwm8SWW), do DevDojo. Uso a numeração original das aulas para ligar cada trecho de código ao vídeo correspondente.

O objetivo é conseguir resolver um problema em Java e explicar as decisões que tomei. Por exemplo, uma playlist serve para praticar associação entre objetos, ordem de reprodução e cálculo da duração total.

## Como acompanhar

- [Índice oficial das aulas](https://github.com/devdojobr/maratona-java-virado-no-jiraya#readme)
- [Branches dos módulos](https://github.com/GustavoKomatsuO/java_DevDojo/branches)
- [PRs de estudo](https://github.com/GustavoKomatsuO/java_DevDojo/pulls?q=is%3Apr)
- [Histórico de aulas em develop](https://github.com/GustavoKomatsuO/java_DevDojo/commits/develop/)

## Módulos e pastas

Cada módulo tem uma branch numerada e uma pasta em `src/modulos/`. O número do módulo indica a posição na organização do repositório. O número da aula segue o curso.

| Módulo | Branch | Pasta | Aulas |
| --- | --- | --- | --- |
| Tipos primitivos | `01-tipos-primitivos` | `m01_TiposPrimitivos` | 10 a 14 |
| Operadores | `02-operadores` | `m02_Operadores` | 15 a 19 |

Esses nomes mostram o padrão de organização. Os arquivos de cada módulo ficam disponíveis no GitHub depois do primeiro push da respectiva branch.

## Trilha de Java

| Etapa | O que praticar |
| --- | --- |
| Fundamentos | Tipos, casting, operadores, decisões, laços e arrays |
| Orientação a objetos | Classes, métodos, encapsulamento, construtores, associação, herança, interfaces e polimorfismo |
| Tratamento de dados | Exceções, strings, datas, arquivos e comparação de objetos |
| Coleções | Listas, conjuntos, mapas, filas, ordenação e generics |
| Java funcional | Lambdas, referências de método, Optional e Stream API |
| Organização do código | Builder, Factory, Singleton, DTO e records |
| Persistência e testes | Maven, Docker, MySQL, JDBC, transações e JUnit |

O código das aulas fica aqui. A aplicação de Java e Spring Boot no [projeto de streaming de música](https://github.com/KusKusDosKlan/streaming_de_musica) é acompanhada no repositório da equipe.

## Como executar um exemplo

1. Instale o JDK 17 e clone o repositório.

   ```bash
   git clone https://github.com/GustavoKomatsuO/java_DevDojo.git
   cd java_DevDojo
   git fetch origin
   git branch --remotes
   ```

2. Escolha uma branch publicada que contenha o módulo. Use `git switch develop` para os módulos já integrados.
3. Abra a pasta no IntelliJ IDEA e configure o JDK 17. Se necessário, marque `src` como **Sources Root**.
4. Abra a classe com o método `main` e clique em **Run**. No módulo de tipos primitivos, por exemplo, o caminho de referência é `src/modulos/m01_TiposPrimitivos/Casting.java`.

## Como registro cada aula

Crio a branch do módulo a partir de `develop`. Cada commit de estudo corresponde a uma aula e leva o título dela, sem prefixo. Por exemplo, o histórico de tipos primitivos pode ficar assim.

```text
Aula 10 - Tipos primitivos pt 01 - convenções de variáveis
Aula 11 - Tipos primitivos pt 02 - declaração e tamanho em memória
Aula 12 - Tipos primitivos pt 03 - casting
```

Se uma decisão precisar de contexto, registro a explicação no corpo do commit, abaixo do título. Para a aula 12, por exemplo, vale explicar por que converter `1000` de `int` para `byte` produz `-24`.

## Pull requests

Ao terminar um módulo, abro uma PR da branch numerada para `develop`. O [modelo de PR](.github/pull_request_template.md) reúne o objetivo, as aulas estudadas, os conhecimentos adquiridos e os exercícios. Marco apenas o que já concluí.

**Exemplo de título**  
`Módulo 01 - Tipos primitivos (aulas 10 a 14)`

Uso o merge que preserva os commits individuais das aulas. A branch `main` reúne os módulos consolidados a partir de `develop`.
