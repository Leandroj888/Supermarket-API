# Supermarket API

API REST para gerenciamento simplificado de um supermercado, desenvolvida como desafio prático para aplicação de padrões de projeto, princípios SOLID e boas práticas de desenvolvimento de software utilizando Java e Spring Boot.

## Objetivos

- Aplicar padrões de projeto em um cenário prático.
- Exercitar os princípios SOLID.
- Desenvolver uma API REST com separação de responsabilidades.
- Trabalhar com persistência de dados e relacionamentos entre entidades.
- Implementar regras de negócio extensíveis e de fácil manutenção.

## Tecnologias utilizadas

- Java 25
- Spring Boot
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- SQLite
- Maven
- Swagger / OpenAPI

## Funcionalidades

- Cadastro e gerenciamento de clientes.
- Cadastro e gerenciamento de produtos.
- Registro de vendas e seus respectivos itens.
- Atualização automática do estoque.
- Cálculo de descontos por meio de estratégias extensíveis.
- Desconto para clientes aniversariantes.
- Validação de dados.
- Tratamento centralizado de exceções.
- Gerenciamento transacional das operações.

## Padrões de projeto e boas práticas

| Padrão ou conceito | Aplicação |
|---|---|
| Strategy | Implementação de diferentes estratégias de desconto. |
| Repository | Abstração da camada de persistência. |
| DTO | Transferência de dados entre a API e seus consumidores. |
| Mapper | Conversão entre entidades e DTOs. |
| Dependency Injection | Gerenciamento de dependências pelo Spring. |
| Context Object | Encapsulamento das informações necessárias às estratégias de desconto. |
| Aggregate Root | Gerenciamento dos itens de venda pela entidade Sale. |

O projeto também busca aplicar os princípios SOLID, KISS, DRY e Separation of Concerns.

## Arquitetura

O projeto utiliza uma arquitetura em camadas, organizada nos seguintes pacotes:

```text
br.com.junges.supermarket
├── configurations
├── controllers
├── dtos
├── entities
├── exceptions
├── interfaces
├── mappers
├── repositories
├── services
└── strategies
```

## Pré-requisitos

- Java 25
- Maven
- Git

## Instalação

No Linux, pode-se utilizar o SDKMAN! para instalar e gerenciar diferentes versões do Java.

```bash
sdk install java 25-tem
sdk use java 25-tem
```

Verifique as versões instaladas:

```bash
java -version
mvn -version
```

## Compilação

Na raiz do projeto, execute:

```bash
mvn clean install
```

## Inicialização

Para iniciar a aplicação:

```bash
mvn spring-boot:run
```

A aplicação estará disponível em:

http://127.0.0.1:8080

## Documentação da API — Swagger

A documentação interativa permite consultar e testar os endpoints disponibilizados pela aplicação.

**Swagger UI:**

http://127.0.0.1:8080/swagger-ui.html

**Especificação OpenAPI:**

http://127.0.0.1:8080/v3/api-docs

## Banco de dados

O projeto utiliza SQLite como banco de dados local, dispensando a instalação de um servidor de banco de dados dedicado.

O arquivo `supermarket.db` é gerado automaticamente durante a execução da aplicação.

## Considerações finais

Este projeto possui finalidade educacional e foi desenvolvido para consolidar conhecimentos sobre Java, Spring Boot, padrões de projeto e arquitetura de software.

Seu escopo é intencionalmente simplificado, priorizando a qualidade do código, a organização das responsabilidades e a aplicação prática dos conceitos estudados.

## Autor

**Leandro Jorge Junges**

Desenvolvedor de Software.