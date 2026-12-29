# Java Spring Cache

Projeto didático desenvolvido com Java e Spring Boot para demonstrar a abstração de cache do Spring por meio de consultas de livros identificadas por ISBN.

A aplicação evidencia como uma chamada repetida com a mesma chave pode reutilizar o resultado armazenado, evitando a execução novamente da operação simulada.

## Objetivos

- Habilitar o mecanismo de cache do Spring em uma aplicação Spring Boot.
- Demonstrar o uso de `@Cacheable` em uma operação de consulta por ISBN.
- Comparar consultas que exigem a execução do método com consultas atendidas pelo cache.
- Verificar por testes automatizados a reutilização de resultados e o isolamento entre ISBNs diferentes.

## Tecnologias

| Tecnologia | Versão / utilização |
|---|---|
| Java | 21 |
| Spring Boot | 3.4.5 |
| Spring Cache | Abstração de cache do Spring |
| Maven Wrapper | 3.3.2 |
| Maven | 3.9.9, configurado pelo Wrapper |
| Lombok | Geração de métodos de acesso e construtor |
| JUnit 5 e Spring Boot Test | Testes automatizados |

As versões são declaradas nos arquivos `pom.xml` e `.mvn/wrapper/maven-wrapper.properties`.

## Arquitetura e funcionamento

A aplicação é organizada em componentes simples:

- `CacheApplication`: ponto de entrada do Spring Boot e habilitação do cache com `@EnableCaching`.
- `repository/LivroRepository`: contrato para consulta de livros por ISBN.
- `repository/LivroSimplesRepository`: implementação da consulta simulada; o método `getByIsbn` utiliza `@Cacheable("livro")`.
- `model/Livro`: modelo com ISBN e título.

O cache utilizado é local e em memória, por meio do gerenciador simples auto-configurado pelo Spring Boot (`ConcurrentMapCacheManager`). Não há provedor externo configurado.

### Fluxo resumido

1. A aplicação recebe uma chamada ao método de consulta por ISBN.
2. O Spring verifica se existe resultado para a chave no cache `livro`.
3. Se houver resultado, ele é reutilizado e o método não precisa executar novamente.
4. Se não houver resultado, a operação simulada é executada e seu retorno é armazenado.

## Pré-requisitos

- JDK 21 instalado e disponível no `PATH`.
- Git para clonar o repositório.
- Acesso à internet na primeira execução do Maven Wrapper, para obter a distribuição Maven configurada.

Não é necessário instalar Maven separadamente: o projeto inclui Maven Wrapper para Linux/macOS (`mvnw`) e Windows (`mvnw.cmd`).

## Obter o projeto

```bash
git clone https://github.com/bispobr/java-Spring-Cache.git
cd java-Spring-Cache
```

## Configuração

A propriedade `cache.simulacao.atraso-ms` controla, em milissegundos, o tempo de espera da operação simulada.

Arquivo: `src/main/resources/application.properties`.

```properties
cache.simulacao.atraso-ms=3000
```

O valor padrão versionado é `3000` ms. O repositório não exige credenciais, banco de dados ou serviços externos para a demonstração descrita.

Nos testes, essa propriedade é definida como `0` para evitar esperas reais.

## Executar a aplicação

Em Linux/macOS:

```bash
./mvnw spring-boot:run
```

No Windows:

```bat
mvnw.cmd spring-boot:run
```

A demonstração é executada de forma síncrona durante a inicialização da aplicação por um `CommandLineRunner`. Ela realiza seis consultas, repetindo ISBNs para evidenciar o reaproveitamento de resultados.

Para interromper a aplicação, utilize `Ctrl+C` no terminal.

## Executar os testes

Em Linux/macOS:

```bash
./mvnw test
```

No Windows:

```bat
mvnw.cmd test
```

Os testes automatizados verificam:

- Reutilização do mesmo objeto retornado para consultas repetidas com o mesmo ISBN.
- Separação dos resultados para ISBNs diferentes e reutilização independente de cada chave.

O contexto de testes define o atraso simulado como zero e limpa o cache antes de cada teste.

Para executar as verificações do ciclo Maven até a fase `verify`:

```bash
./mvnw verify
```

## Resultados registrados

Na validação documentada do projeto:

- **Testes automatizados:** 2 executados, 0 falhas, 0 erros e 0 ignorados.
- **Build Maven:** `BUILD SUCCESS` na execução de `mvnw verify`.
- **Demonstração funcional:** seis consultas observadas; o comportamento temporal foi compatível com duas faltas de cache e quatro acertos.

Esses resultados correspondem à execução registrada na validação do projeto; não representam garantia para alterações futuras ou para outros ambientes.

## Limitações

- O cache é local ao processo e não é compartilhado entre instâncias.
- Os dados não são persistidos e são perdidos quando a aplicação é encerrada.
- Não há configuração explícita de TTL, tamanho máximo ou política de expiração.
- A demonstração utiliza uma operação simulada com atraso configurável; não representa integração real com banco de dados ou serviço externo.
- O projeto não disponibiliza API REST, interface web ou mecanismo de autenticação.

A configuração atual é adequada ao objetivo didático do repositório. Um cenário de produção exigiria avaliação específica de provedor, expiração, capacidade, invalidação e compartilhamento do cache.

## Conceitos adicionais do Spring Cache

A abstração do Spring também oferece `@CachePut`, `@CacheEvict` e `@Caching`. Essas anotações são conceitos relacionados ao framework, mas não fazem parte do fluxo implementado e demonstrado neste projeto. A implementação atual utiliza `@EnableCaching` e `@Cacheable`.

## Licença

Não foi identificada uma declaração de licença no repositório consultado. Consulte o proprietário antes de reutilizar ou redistribuir o conteúdo.
