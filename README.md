# Entrega Fácil

Sistema de gestão de entregas, cadastro de empresas e entregadores, pedidos com acompanhamento de status e atribuição de entregadores.

Projeto de estudo em desenvolvimento.

## Tecnologias Principais

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Flyway
- Angular
- Docker


## Estrutura do repositório

- `entregafacil-api`: API Spring Boot
- `entregafacil-web`: Front-end Angular

## Funcionalidades 

- Cadastro de empresas e entregadores
- Criação de pedidos com mudança de status e histórico
- Atribuição de entregador
- Painel de pedidos atualizado em tempo real
- Mapa com pedidos e posição dos entregadores

## Pré-requisitos

- **Java 21**
- **Docker**
- **Node.js LTS**

O Maven não precisa ser instalado, porque o projeto usa o wrapper `mvnw`.

## Como rodar

### 1. Banco de dados

```bash
docker run --name entregafacil-db \
  -e POSTGRES_DB=entregafacil \
  -e POSTGRES_USER=sa \
  -e POSTGRES_PASSWORD=sa \
  -p 15432:5432 \
  -v entregafacil-pgdata:/var/lib/postgresql/data \
  -d postgres:17-alpine
```

Na primeira vez, o comando cria o container. Depois, inicie com `docker start entregafacil-db`.

### 2. API

```bash
cd entregafacil-api
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`. As migrações do banco rodam automaticamente pelo Flyway.

### 3. Front

```bash
cd entregafacil-web
npm install
npm start
```

A aplicação sobe em `http://localhost:4200`.
