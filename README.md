# Java Spring Cache

Projeto de estudo desenvolvido com Java e Spring Boot para demonstrar o uso de mecanismos de cache da plataforma Spring.

O foco do projeto é explorar a abstração de cache disponibilizada pelo Spring Framework e compreender como o armazenamento temporário de resultados pode reduzir operações desnecessárias e melhorar o desempenho de aplicações.

## Objetivos

- Demonstrar a configuração de cache no Spring Boot
- Explorar a abstração `org.springframework.cache`
- Compreender o funcionamento do cache em métodos da aplicação
- Praticar testes automatizados relacionados ao projeto

## Tecnologias

- Java 21
- Spring Boot 3.4.5
- Spring Cache
- Lombok
- Maven
- JUnit 5
- Mockito

## Como executar

Clone o repositório:

```bash
git clone https://github.com/bispobr/java-Spring-Cache.git
cd java-Spring-Cache
```

Execute a aplicação com Maven:

```bash
mvn spring-boot:run
```

## Testes

Execute os testes automatizados com:

```bash
mvn test
```

Os testes de cache configuram o atraso da operação simulada como zero. Assim, verificam o comportamento do cache sem aguardar o tempo usado pela demonstração da aplicação.

## Funcionamento do cache

A aplicação habilita o cache com `@EnableCaching` e utiliza `@Cacheable("livro")` no método de consulta por ISBN.

Como não há um provedor externo de cache configurado, o Spring Boot utiliza o gerenciador simples em memória (`ConcurrentMapCacheManager`). Nesse modo:

- Os dados ficam armazenados localmente no processo da aplicação.
- As entradas não são compartilhadas entre diferentes instâncias da aplicação.
- O conteúdo não é persistido; é perdido quando a aplicação é encerrada ou reiniciada.
- Não há configuração explícita de TTL, limite de tamanho ou política de expiração neste projeto.

Essa configuração é adequada ao objetivo didático do repositório. Ela não representa uma estratégia de cache distribuído ou persistente para ambientes de produção.

## Demonstração executada na inicialização

A aplicação possui um `CommandLineRunner` que realiza consultas demonstrativas de forma síncrona durante a inicialização. A demonstração faz seis chamadas, com repetição de ISBNs para evidenciar o reaproveitamento dos resultados armazenados.

A operação simulada aguarda três segundos por execução efetiva do método. Quando uma consulta é atendida pelo cache, essa espera não é repetida.

O tempo é configurado pela propriedade `cache.simulacao.atraso-ms`, em milissegundos, definida em `src/main/resources/application.properties`. O valor padrão do projeto é `3000`. Os testes sobrescrevem essa propriedade com `0` para evitar esperas reais e manter a execução rápida.

## Conceito de cache

O cache permite armazenar temporariamente resultados de operações que podem ser reutilizados em chamadas posteriores.

Em uma aplicação Spring, a abstração de cache pode ser utilizada para evitar a execução repetida de operações custosas, como consultas a bancos de dados ou chamadas a serviços externos.

Fluxo simplificado:

```text
Requisição
    │
    ▼
Método da aplicação
    │
    ▼
Existe resultado no cache?
    │
    ├── Sim ──► Retorna resultado armazenado
    │
    └── Não
          │
          ▼
    Executa operação
          │
          ▼
    Armazena resultado
          │
          ▼
    Retorna resultado
```

## Principais conceitos do Spring Cache

A abstração de cache do Spring fornece anotações como:

- `@Cacheable` — utiliza o cache para evitar a execução desnecessária de um método.
- `@CachePut` — executa o método e atualiza o valor armazenado no cache.
- `@CacheEvict` — remove entradas do cache.
- `@Caching` — permite combinar diferentes operações de cache.
- `@EnableCaching` — habilita o suporte de cache na aplicação.

## Observação

Este repositório tem caráter didático e está focado no estudo do mecanismo de cache do Spring Boot.

## Status

Projeto de estudo para prática de implementação e testes de cache utilizando Spring Boot.
