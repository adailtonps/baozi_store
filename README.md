# Baozi Store — API REST

API REST desenvolvida para a **Baozi Store**, uma pequena loja especializada na venda de pães chineses. O projeto foi desenvolvido como atividade prática da disciplina de **Desenvolvimento Web Back-End**, com o objetivo de aplicar conceitos de desenvolvimento de APIs REST, persistência de dados e operações CRUD.

## Sobre o projeto

A aplicação permite o gerenciamento de **clientes, produtos e pedidos** da loja.

Por meio da API, é possível:

- Cadastrar clientes;
- Consultar clientes;
- Cadastrar produtos;
- Consultar produtos;
- Atualizar produtos;
- Registrar pedidos;
- Consultar pedidos;
- Atualizar pedidos;
- Excluir registros.

Os pedidos relacionam um **cliente**, um **produto** e a **quantidade solicitada**.

## Tecnologias utilizadas

- **Java**
- **Spring Boot**
- **Spring Web / Spring MVC**
- **Spring Data JPA**
- **Hibernate**
- **Banco de dados relacional**
- **Maven**
- **Postman**
- **Git e GitHub**

## Estrutura do projeto

O projeto está organizado seguindo uma separação de responsabilidades entre as principais camadas da aplicação:

```text
src
└── main
    └── java
        └── com.uninter.baozi_store
            ├── controller
            ├── model
            ├── repository
            └── service
```

### Model

Contém as entidades que representam os dados da aplicação:

- `Cliente`
- `Produto`
- `Pedido`

### Repository

Responsável pelo acesso e persistência dos dados utilizando o **Spring Data JPA**.

### Service

Concentra as regras de negócio da aplicação, como validações de clientes, produtos, estoque e pedidos.

### Controller

Disponibiliza os endpoints REST utilizados para realizar as operações sobre as entidades.

## Entidades

### Cliente

Representa os clientes cadastrados na loja.

Principais atributos:

- `id`
- `nome`
- `clienteDesde`

### Produto

Representa os produtos comercializados pela Baozi Store.

Principais atributos:

- `id`
- `nome`
- `preco`
- `estoque`

### Pedido

Representa uma compra realizada por um cliente.

Principais atributos:

- `id`
- `cliente`
- `produto`
- `quantidade`

O pedido possui relacionamentos com as entidades `Cliente` e `Produto`.

## Principais endpoints

### Cliente

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/cliente` | Cadastra um cliente |
| `GET` | `/cliente` | Lista todos os clientes |
| `GET` | `/cliente/{id}` | Consulta um cliente por ID |
| `DELETE` | `/cliente/{id}` | Exclui um cliente |

### Produto

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/produto` | Cadastra um produto |
| `GET` | `/produto` | Lista todos os produtos |
| `GET` | `/produto/{id}` | Consulta um produto por ID |
| `PUT` | `/produto/{id}` | Atualiza um produto |
| `DELETE` | `/produto/{id}` | Exclui um produto |

### Pedido

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/pedido` | Registra um pedido |
| `GET` | `/pedido` | Lista todos os pedidos |
| `GET` | `/pedido/{id}` | Consulta um pedido por ID |
| `PUT` | `/pedido/{id}` | Atualiza um pedido |
| `DELETE` | `/pedido/{id}` | Exclui um pedido |

## Exemplo de criação de um pedido

Para registrar um pedido, é necessário informar o cliente, o produto e a quantidade:

```json
{
    "clienteId": 1,
    "produtoId": 1,
    "quantidade": 5
}
```

A API verifica se o cliente e o produto existem e se existe quantidade suficiente em estoque antes de registrar o pedido.

## Como executar o projeto

### Pré-requisitos

Para executar o projeto localmente, é necessário ter instalado:

- Java
- Maven
- Banco de dados configurado conforme as propriedades da aplicação

### Executando a aplicação

Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

Entre na pasta do projeto:

```bash
cd baozi_store
```

Execute a aplicação com Maven:

```bash
./mvnw spring-boot:run
```

No Windows, também pode ser utilizado:

```bash
mvnw.cmd spring-boot:run
```

Após iniciar a aplicação, os endpoints estarão disponíveis na porta configurada pelo projeto.

## Testes com Postman

Os endpoints foram testados utilizando o **Postman**, realizando operações de:

- Criação de clientes;
- Criação de produtos;
- Criação de pedidos;
- Listagem dos registros;
- Consulta por ID;
- Atualização de registros;
- Exclusão de registros.

## Objetivo acadêmico

O projeto foi desenvolvido com o objetivo de praticar conceitos fundamentais do desenvolvimento Back-End, incluindo:

- Criação de APIs REST;
- Arquitetura em camadas;
- Mapeamento objeto-relacional com JPA;
- Relacionamento entre entidades;
- Operações CRUD;
- Validação de dados;
- Regras de negócio;
- Persistência em banco de dados;
- Testes de endpoints utilizando Postman.

## Autor

**Adailton Pereira Silveira**

Estudante de Engenharia de Software e desenvolvedor Backend em formação, com foco em **Java e Spring Boot**.
