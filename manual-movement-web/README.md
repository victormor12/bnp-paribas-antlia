# Aplicação Web de Movimentos Manuais

Aplicação web para consulta e inclusão de movimentos manuais, desenvolvida em Angular e integrada à API de Movimentos Manuais.

Nome técnico do projeto:

```text
manual-movement-web
```

## Objetivo

Disponibilizar uma interface simples para:

- consultar todos os movimentos manuais cadastrados;
- selecionar produtos e códigos Cosif;
- incluir um novo movimento manual;
- informar ao usuário os estados de carregamento, sucesso, ausência de dados e erro.

## Tecnologias utilizadas

- Angular CLI `22.0.7`;
- Angular `22.0.7`;
- Node.js `22.23.1` LTS;
- npm `10.9.8`;
- TypeScript `6.0.3`;
- RxJS `7.8.2`;
- SCSS para os estilos;
- Vitest e jsdom para os testes automatizados.

As versões do Node.js e do npm estão declaradas no `package.json`. Os arquivos `.nvmrc` e `.node-version` permitem que o ambiente utilize a versão correta do Node.js.

## Funcionalidades

### Consulta de movimentos

Ao abrir a aplicação, todos os movimentos são consultados automaticamente. A consulta não possui filtros por mês ou ano.

A tabela de resultados apresenta:

- mês;
- ano;
- código do produto;
- descrição do produto;
- número do lançamento;
- descrição do movimento;
- valor formatado em Real, de acordo com o padrão brasileiro.

Quando não existem registros, a tela apresenta uma mensagem informativa. Em caso de falha, é exibida uma mensagem de erro com a opção de tentar novamente.

### Inclusão de movimento

O formulário começa desabilitado. As ações disponíveis são:

- `Novo`: limpa e habilita os campos para uma nova inclusão;
- `Limpar`: cancela o preenchimento, limpa e desabilita os campos;
- `Incluir`: valida os dados e envia o movimento para a API.

Durante a inclusão, os campos e botões ficam bloqueados para impedir envios repetidos.

Após uma inclusão bem-sucedida:

1. uma mensagem de confirmação é apresentada;
2. o formulário é limpo e desabilitado;
3. a lista de movimentos é consultada novamente;
4. o novo registro passa a ser exibido na tabela.

Se a inclusão falhar, os valores preenchidos são mantidos para que o usuário possa corrigir os dados e tentar novamente.

### Seleção de produto e Cosif

Somente produtos ativos são apresentados no campo de seleção.

Ao selecionar um produto:

1. o Cosif anteriormente selecionado é removido;
2. os códigos Cosif vinculados ao produto são consultados na API;
3. somente códigos Cosif ativos são apresentados;
4. cada opção é exibida no formato `COD_COSIF - (COD_CLASSIFICACAO)`.

O campo Cosif permanece desabilitado até que um produto seja selecionado e a consulta seja concluída.

## Regras de validação

Antes do envio, a aplicação verifica:

- mês obrigatório, com valor entre `1` e `12`;
- ano obrigatório, com valor entre `1` e `9999`;
- produto obrigatório, com código de até 4 caracteres;
- Cosif obrigatório, com código de até 11 caracteres;
- valor obrigatório e maior ou igual a `0,01`;
- descrição obrigatória, limitada a 50 caracteres e não composta somente por espaços.

Essas validações melhoram a experiência de preenchimento, mas não substituem as regras do serviço. A API continua responsável pela validação definitiva dos dados e pelas regras de negócio.

## Integração com o serviço

A aplicação depende do projeto [API de Movimentos Manuais](../manual-movement-api/README.md), que deve estar em execução no endereço:

```text
http://localhost:8080
```

Recursos HTTP consumidos:

```http
GET /api/products
GET /api/products/{productCode}/cosifs
GET /api/manual-movements
POST /api/manual-movements
```

Durante o desenvolvimento, o arquivo `proxy.conf.json` encaminha as requisições iniciadas por `/api` para o serviço local. Isso permite utilizar endereços relativos no código e evita bloqueios de CORS no ambiente de desenvolvimento.

Os detalhes sobre banco de dados, execução e regras internas do serviço estão documentados no projeto da API.

## Organização da aplicação

```text
src/app/
├── core/
│   ├── models/
│   ├── services/
│   └── utils/
├── features/
│   └── manual-movements/
│       ├── components/
│       │   ├── manual-movement-form/
│       │   └── manual-movements-grid/
│       ├── models/
│       └── manual-movements-page.component.*
├── app.config.ts
├── app.routes.ts
└── app.ts
```

Responsabilidades:

- `core/models`: contratos de dados utilizados na integração;
- `core/services`: comunicação HTTP com a API;
- `core/utils`: funções compartilhadas para tratamento de erros;
- `features/manual-movements`: componentes e regras de apresentação da funcionalidade.

## Decisões de arquitetura

### Componentes autônomos

Foram utilizados componentes autônomos do Angular. A página principal é carregada sob demanda pela configuração de rotas.

### Separação de responsabilidades

O formulário é responsável pelo preenchimento, validação e seleção de Cosifs. A tabela é responsável apenas pela apresentação dos movimentos. A página coordena as consultas, a inclusão e as mensagens apresentadas ao usuário.

### Estado local

Os estados da tela são mantidos por meio de sinais do Angular. Não foi incluída uma biblioteca de estado global porque a aplicação possui uma única funcionalidade e não compartilha estado entre diferentes áreas.

### Formulário reativo

O formulário utiliza a abordagem de formulários reativos do Angular, com controles tipados, validações centralizadas e controle explícito de habilitação e desabilitação.

### Atualização da interface

Os componentes utilizam a estratégia `OnPush` para tornar a atualização da tela previsível e compatível com os sinais e fluxos assíncronos utilizados na aplicação.

### Tratamento de erros

As mensagens devolvidas pela API são reaproveitadas sempre que possível. Falhas de comunicação recebem uma mensagem específica para orientar o usuário.

## Como executar

### Pré-requisitos

- Node.js `22.23.1`;
- npm `10.9.8`;
- API de Movimentos Manuais em execução na porta `8080`.

### Instalação

Na pasta do projeto, execute:

```bash
nvm install
nvm use
npm install -g npm@10.9.8
npm ci
```

O Angular CLI já está instalado nas dependências do projeto. Não é necessária uma instalação global.

### Execução local

Com a API em execução, inicie a aplicação web:

```bash
npm start
```

A aplicação estará disponível em:

```text
http://localhost:4200
```

## Testes automatizados

Os testes utilizam Vitest, jsdom, Angular TestBed e as ferramentas de simulação de requisições HTTP do Angular.

A cobertura criada verifica:

- inicialização do componente principal;
- consulta de produtos;
- consulta de Cosifs por produto;
- consulta de movimentos;
- inclusão de movimento e conteúdo enviado à API;
- leitura das mensagens de erro da API;
- tratamento de falhas de comunicação;
- estado inicial desabilitado do formulário;
- habilitação do formulário pelo botão `Novo`;
- carregamento dos Cosifs após a seleção do produto;
- geração correta dos dados de inclusão;
- carregamento da tabela de movimentos;
- associação da descrição do produto ao movimento.

Para executar os testes uma única vez:

```bash
npm test -- --watch=false
```

Para executar os testes continuamente durante o desenvolvimento:

```bash
npm test
```

## Compilação de produção

Para gerar os arquivos otimizados:

```bash
npm run build
```

Os arquivos são gerados em:

```text
dist/manual-movement-web
```

A compilação também verifica os tipos TypeScript, os modelos de página do Angular e os limites de tamanho definidos no `angular.json`.

## Qualidade do código

O TypeScript está configurado para impedir, entre outros problemas:

- retornos implícitos inconsistentes;
- continuidade acidental entre condições `switch`;
- variáveis locais sem utilização;
- parâmetros sem utilização;
- acesso inseguro a propriedades indexadas.

Essas verificações são executadas durante a compilação e ajudam a evitar código sem uso ou comportamentos inesperados.

## Situação atual

O escopo atual contempla:

- consulta completa de movimentos;
- inclusão de movimentos;
- consulta de produtos e Cosifs;
- validação dos campos;
- mensagens de carregamento, sucesso, ausência de registros e erro;
- adaptação para diferentes tamanhos de tela;
- testes automatizados das principais regras da interface e da integração;
- compilação de produção validada.
