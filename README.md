# BNP Paribas Antlia

Monorepo do sistema de movimentos manuais, composto por uma API Spring Boot e uma aplicação web Angular.

## Estrutura

- `manual-movement-api/`: backend Java/Spring Boot
- `manual-movement-web/`: frontend Angular

## Executar o backend

```bash
cd manual-movement-api
./mvnw spring-boot:run
```

## Executar o frontend

Em outro terminal:

```bash
cd manual-movement-web
npm install
npm start
```

O frontend utiliza `proxy.conf.json` durante o desenvolvimento para encaminhar as chamadas da API.

Consulte os arquivos `README.md` de cada aplicação para requisitos e instruções adicionais.
