# Manual Movement API

API REST para gerenciamento de movimentos manuais, desenvolvida em `Java 21`, `Spring Boot 3.5.15`, `Spring Data JPA` e `H2`.

O projeto foi estruturado com uma abordagem leve de `DDD + arquitetura hexagonal`, mantendo a separação entre:
- domínio
- aplicação
- adapters de entrada
- adapters de saída

## Objetivo

Disponibilizar operações de backend para:
- listar produtos
- listar cosifs por produto
- listar movimentos manuais
- criar movimentos manuais

## Funcionalidades

### 1. Listar produtos

Retorna os produtos cadastrados como dados de domínio.

Endpoint:

```http
GET /api/products
```

### 2. Listar cosifs por produto

Retorna os cosifs vinculados a um produto específico.

Endpoint:

```http
GET /api/products/{productCode}/cosifs
```

Regra:
- se o produto não existir, a API retorna `404 Not Found`

### 3. Listar movimentos manuais

Retorna todos os movimentos manuais sem filtro.

Endpoint:

```http
GET /api/manual-movements
```

Observação:
- a consulta está sem filtro por `mês` e `ano`, conforme o escopo atual

### 4. Criar movimento manual

Cria um novo movimento manual.

Endpoint:

```http
POST /api/manual-movements
```

Payload de exemplo:

```json
{
  "month": 2,
  "year": 2019,
  "productCode": "P001",
  "cosifCode": "COSIF000001",
  "description": "Movimento criado manualmente",
  "amount": 150.75
}
```

## Regras de negócio implementadas

Na criação de um movimento:
- `productCode` deve existir
- `cosifCode` deve existir para o produto informado
- produto deve estar ativo
- cosif deve estar ativo
- `month` deve estar entre `1` e `12`
- `year` deve ser maior que `0`
- `amount` deve ser maior que `0`
- `description` é obrigatória
- `NR_LANCAMENTO` é gerado com base no último lançamento do mesmo `mês/ano` + `1`
- `COD_USUARIO` é preenchido automaticamente com `TESTE`
- `DAT_MOVIMENTO` é preenchido automaticamente com a data/hora atual

## Dados de domínio carregados automaticamente

As tabelas abaixo são tratadas como dados de domínio:
- `PRODUTO`
- `PRODUTO_COSIF`

Na subida da aplicação:
- o schema é criado automaticamente
- os dados de domínio são carregados automaticamente

Arquivo de carga:

- [data.sql](/Users/morais/Projects/bnp-paribas-antlia/manual-movement-api/src/main/resources/data.sql)

Observação:
- a tabela `MOVIMENTO_MANUAL` não recebe carga inicial automática

## Banco de dados

Banco utilizado localmente:
- `H2` em memória

Configuração principal:
- URL: `jdbc:h2:mem:manualmovement`
- console H2: `http://localhost:8080/h2-console`

Credenciais:
- user: `sa`
- password: vazio

## Como rodar localmente

### Pré-requisitos

- `JDK 21`
- Maven ou Maven Wrapper

Observação importante:
- o projeto está configurado para `Java 21`
- se o seu terminal estiver apontando para outra versão do Java, ajuste o `JAVA_HOME` antes de executar

Exemplo no macOS:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
```

### Subir a aplicação

Com Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Ou com Maven:

```bash
mvn spring-boot:run
```

Aplicação disponível em:

```text
http://localhost:8080
```

### Executar build e testes

```bash
mvn clean test
```

## Testes manuais com Postman

Existe uma collection pronta para importação no Postman:

- [manual-movement-api.postman_collection.json](/Users/morais/Projects/bnp-paribas-antlia/manual-movement-api/postman/manual-movement-api.postman_collection.json)

Ela já contém:
- listagem de produtos
- listagem de cosifs por produto
- listagem de movimentos
- criação de movimento
- cenários de erro para validação e produto inexistente

Variável configurada na collection:

```text
baseUrl = http://localhost:8080
```

## Estrutura do projeto

Principais contextos:
- `product`
- `movement`
- `shared`

Organização por responsabilidade:
- `domain`: regras e contratos do domínio
- `application`: casos de uso e DTOs de aplicação
- `adapter/in`: entrada HTTP
- `adapter/out`: persistência

## Respostas de erro

A API possui tratamento global para:
- erro de validação de request (`400`)
- erro de negócio/domínio (`400`)
- recurso não encontrado (`404`)
- erro interno inesperado (`500`)

## Estado atual

No escopo atual do backend, estão implementados:
- catálogo de produtos e cosifs
- criação de movimento manual
- consulta de movimentos manuais
- carga automática dos dados de domínio
- testes unitários e de integração

