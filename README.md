# Checkpoint 2 - API REST de Pedidos

**Disciplina:** Arquitetura SOA e Web Services  
**Professor:** Carlos Eduardo Machado de Oliveira  
**Turma:** 3ESPG

## Integrantes

| Nome | RM |
|------|----|
| Felipe Braunstein e Silva | RM554483 |
| Felipe do Nascimento Fernandes | RM554598 |
| Henrique Ignacio Bartalo | RM555274 |
| Gustavo Henrique Martins | RM556956 |

## Descrição

API REST desenvolvida com Spring Boot para gerenciamento de pedidos de clientes, com operações CRUD completas, persistência em banco H2 e versionamento do banco com Flyway.

## Tecnologias Utilizadas

- Java 21
- Spring Boot 3.4.4
- Spring Web
- Spring Data JPA
- Spring Validation
- H2 Database
- Flyway
- Maven

## Estrutura do Projeto

```text
src/main/java/br/com/fiap3espg/checkpoint2/
├── Checkpoint2Application.java
├── controller/
│   └── PedidoController.java
├── model/
│   └── Pedido.java
├── repository/
│   └── PedidoRepository.java
└── service/
    └── PedidoService.java
```

## Regras da Entidade `Pedido`

- `id`: identificador gerado automaticamente
- `clienteNome`: obrigatório
- `dataPedido`: preenchido automaticamente com a data atual
- `valorTotal`: não pode ser negativo

## Como Executar o Projeto

### Pré-requisitos

- Java 21 instalado
- Maven instalado

### Passos

1. Clone o repositório.
2. Acesse a pasta do projeto:

```bash
cd checkpoint2
```

3. Execute a aplicação:

```bash
mvn spring-boot:run
```

4. A API ficará disponível em:

```text
http://localhost:8085
```

## Como Testar no Postman

### Base URL

```text
http://localhost:8085
```

### Headers para requisições com body JSON

```text
Content-Type: application/json
```

### 1. Criar um pedido

- Método: `POST`
- URL: `http://localhost:8085/pedidos`

**Body**

```json
{
  "clienteNome": "João da Silva",
  "valorTotal": 150.00
}
```

**Resposta esperada**

```json
{
  "id": 1,
  "clienteNome": "João da Silva",
  "dataPedido": "2026-04-25",
  "valorTotal": 150.0
}
```

**Status esperado:** `201 Created`

### 2. Listar todos os pedidos

- Método: `GET`
- URL: `http://localhost:8085/pedidos`

**Resposta esperada**

```json
[
  {
    "id": 1,
    "clienteNome": "João da Silva",
    "dataPedido": "2026-04-25",
    "valorTotal": 150.0
  }
]
```

**Status esperado:** `200 OK`

### 3. Buscar pedido por ID

- Método: `GET`
- URL: `http://localhost:8085/pedidos/1`

**Status esperado:** `200 OK`

Se o pedido nao existir:

**Status esperado:** `404 Not Found`

### 4. Atualizar um pedido

- Método: `PUT`
- URL: `http://localhost:8085/pedidos/1`

**Body**

```json
{
  "clienteNome": "Maria Souza",
  "valorTotal": 200.00
}
```

**Resposta esperada**

```json
{
  "id": 1,
  "clienteNome": "Maria Souza",
  "dataPedido": "2026-04-25",
  "valorTotal": 200.0
}
```

**Status esperado:** `200 OK`

Se o pedido nao existir:

**Status esperado:** `404 Not Found`

### 5. Deletar um pedido

- Método: `DELETE`
- URL: `http://localhost:8085/pedidos/1`

**Status esperado:** `204 No Content`

Se o pedido nao existir:

**Status esperado:** `404 Not Found`

### 6. Teste de validacao no Postman

Você tambem pode validar as regras da API enviando dados invalidos.

**Exemplo 1: nome vazio**

- Método: `POST`
- URL: `http://localhost:8085/pedidos`

```json
{
  "clienteNome": "",
  "valorTotal": 150.00
}
```

**Exemplo 2: valor negativo**

- Método: `POST`
- URL: `http://localhost:8085/pedidos`

```json
{
  "clienteNome": "Cliente Teste",
  "valorTotal": -10.00
}
```

**Status esperado:** `400 Bad Request`

## Resumo de Todas as URLs

| Metodo | URL | Finalidade |
|--------|-----|------------|
| POST | `http://localhost:8085/pedidos` | Criar pedido |
| GET | `http://localhost:8085/pedidos` | Listar pedidos |
| GET | `http://localhost:8085/pedidos/1` | Buscar pedido por ID |
| PUT | `http://localhost:8085/pedidos/1` | Atualizar pedido |
| DELETE | `http://localhost:8085/pedidos/1` | Deletar pedido |
| GET | `http://localhost:8085/h2-console` | Abrir console do banco H2 |

## Ordem Recomendada de Testes no Postman

1. Faça um `POST` para criar um pedido.
2. Faça um `GET /pedidos` para confirmar que ele foi salvo.
3. Faça um `GET /pedidos/1` para buscar o pedido criado.
4. Faça um `PUT /pedidos/1` para atualizar os dados.
5. Faça um `DELETE /pedidos/1` para remover o pedido.
6. Faça um novo `GET /pedidos/1` para validar o `404`.

## Console H2

Abra no navegador:

```text
http://localhost:8085/h2-console
```

Use os dados abaixo:

| Campo | Valor |
|-------|-------|
| JDBC URL | `jdbc:h2:file:~/checkpoint2db;AUTO_SERVER=TRUE` |
| User | `sa` |
| Password | `password` |

## Comandos Uteis

Executar a aplicacao:

```bash
mvn spring-boot:run
```

Executar os testes:

```bash
mvn test
```

Gerar build do projeto:

```bash
mvn clean package
```

## Observacoes

- O comando correto para subir a aplicacao e `mvn spring-boot:run`.
- O campo `dataPedido` e preenchido automaticamente pela aplicacao.
- O banco H2 esta configurado em arquivo local para persistir os dados.
- O pacote base do projeto e `br.com.fiap3espg.checkpoint2`.
