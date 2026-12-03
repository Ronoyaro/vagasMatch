# VagasMatch — Architecture

## 1. Objetivo

Este documento registra a arquitetura técnica inicial do VagasMatch. O produto será desenvolvido inicialmente como projeto de portfólio, com organização que permita evolução futura para um SaaS lançável.

A arquitetura deve equilibrar qualidade técnica, aprendizado e simplicidade operacional. Não implementar infraestrutura complexa antes de existir uma necessidade concreta.

## 2. Princípios arquiteturais

1. Simplicidade com capacidade de evolução.
2. Separação de responsabilidades entre interface, regras de negócio, persistência e integrações.
3. Baixo acoplamento entre módulos.
4. Regras de negócio testáveis sem serviços externos.
5. Segurança desde o início, especialmente para currículos e dados pessoais.
6. Configuração por ambiente, sem credenciais no código.
7. Evolução incremental, evitando infraestrutura prematura.

## 3. Visão geral

- Frontend: Next.js + TypeScript.
- Backend: Java + Spring Boot.
- Comunicação: API REST com JSON.
- Banco de dados: PostgreSQL.
- Persistência: Spring Data JPA.
- Segurança: Spring Security com autenticação baseada em sessão.
- Migrações: Flyway.
- Ambiente local: Docker Compose para PostgreSQL e infraestrutura necessária.
- Testes: JUnit e Testcontainers no backend, além de testes apropriados no frontend.
- IA: provedor externo acessado exclusivamente pelo backend, por meio de uma camada de integração isolada.

Versões exatas e bibliotecas auxiliares serão definidas na configuração do projeto, verificando compatibilidade no momento da implementação.

## 4. Contexto da aplicação

```mermaid
flowchart TD
    U[Usuário] --> FE[Frontend Next.js]
    FE -->|API REST / JSON| BE[Backend Spring Boot]
    BE --> DB[(PostgreSQL)]
    BE --> AI[Provedor de IA]
    BE --> FS[Armazenamento de arquivos]
```

O armazenamento de arquivos é uma responsabilidade prevista, mas sua tecnologia ainda está pendente. Não assumir armazenamento permanente no sistema de arquivos local.

## 5. Frontend

### 5.1 Tecnologias

Next.js e TypeScript.

### 5.2 Organização

Será utilizada a estrutura convencional do Next.js:

```text
frontend/
└── src/
    ├── app/
    │   ├── (public)/
    │   ├── (auth)/
    │   ├── (dashboard)/
    │   ├── layout.tsx
    │   └── page.tsx
    ├── components/
    │   ├── ui/
    │   └── shared/
    ├── hooks/
    ├── lib/
    ├── services/
    ├── types/
    └── styles/
```

Essa é uma estrutura de referência. Criar diretórios conforme a necessidade, sem pastas vazias ou abstrações sem uso.

Responsabilidades:
- `app/`: rotas, páginas e layouts.
- `components/ui/`: componentes visuais genéricos.
- `components/shared/`: componentes reutilizados em diferentes áreas.
- `hooks/`: hooks personalizados.
- `lib/`: configurações e utilitários de bibliotecas.
- `services/`: comunicação com a API.
- `types/`: tipos TypeScript.
- `styles/`: estilos globais e tokens visuais, respeitando a identidade já definida.

O frontend pode validar formulários para melhorar a experiência, mas o backend continua responsável por validar dados e aplicar regras de negócio.

## 6. Backend

### 6.1 Tecnologias

Java, Spring Boot, Spring Web, Spring Security, Spring Data JPA, PostgreSQL, Flyway, JUnit e Testcontainers.

Adicionar dependências conforme a necessidade e compatibilidade, não por antecipação.

### 6.2 Estilo arquitetural

O backend utilizará um **monólito modular organizado por domínio**, com camadas internas convencionais. Não utilizar microsserviços no MVP.

Estrutura inicial de referência:

```text
backend/
└── src/
    ├── main/
    │   ├── java/<pacote-base>/
    │   │   ├── modules/
    │   │   │   ├── auth/
    │   │   │   ├── user/
    │   │   │   ├── profile/
    │   │   │   ├── resume/
    │   │   │   ├── job/
    │   │   │   └── analysis/
    │   │   ├── shared/
    │   │   └── config/
    │   └── resources/
    │       ├── db/migration/
    │       └── application.yml
    └── test/
```

Cada módulo terá somente as camadas necessárias. Exemplo:

```text
modules/profile/
├── controller/
├── service/
├── repository/
├── entity/
└── dto/
```

Não é obrigatório criar todas as pastas em todos os módulos antecipadamente.

### 6.3 Responsabilidade dos módulos

| Módulo | Responsabilidade |
|---|---|
| `auth` | Login, logout, sessão e autenticação |
| `user` | Dados da conta e ciclo de vida do usuário |
| `profile` | Perfil profissional estruturado |
| `resume` | Currículos, extração e revisão das informações |
| `job` | Descrições de vagas e requisitos identificados |
| `analysis` | Análise, evidências, compatibilidade e recomendações |
| `shared` | Recursos realmente compartilhados |
| `config` | Configurações transversais |

Evitar dependências circulares e acesso direto aos repositórios internos de outros módulos. A comunicação entre módulos deve ocorrer por contratos explícitos.

### 6.4 Camadas

- **Controller:** recebe requisições HTTP e produz respostas; não concentra regras de negócio.
- **Service:** coordena casos de uso e regras da aplicação.
- **Repository:** encapsula acesso e persistência.
- **Entity:** representa dados persistidos; não deve ser exposta diretamente como contrato da API.
- **DTO:** define dados de entrada e saída dos endpoints.

Não criar interfaces, fábricas, adaptadores ou camadas extras sem uma justificativa concreta.

## 7. API e comunicação

Frontend e backend se comunicarão por API REST com JSON.

Diretrizes:
- contratos explícitos de requisição e resposta;
- códigos HTTP adequados;
- validação no backend;
- tratamento de erros padronizado;
- DTOs em vez de entidades JPA expostas;
- documentação dos endpoints e seus requisitos de autenticação;
- CORS restrito às origens necessárias em cada ambiente.

A ferramenta de documentação da API será escolhida durante a configuração do backend.

## 8. Autenticação e segurança

A autenticação utilizará **sessão gerenciada pelo Spring Security**, com cookie de sessão.

Diretrizes:
- cookie `HttpOnly`;
- atributo `Secure` em produção;
- `SameSite` definido conforme a topologia real dos ambientes;
- proteção CSRF para operações que alteram estado;
- CORS restrito;
- não armazenar tokens de sessão no `localStorage`;
- autorização obrigatória no backend para recursos privados;
- cada usuário só pode acessar seus próprios perfis, currículos e análises.

Domínios, `SameSite`, CORS e CSRF precisam ser configurados considerando a topologia real de frontend e backend. Não desabilitar CSRF nem ampliar CORS indiscriminadamente para contornar problemas de integração.

## 9. Banco de dados

PostgreSQL será o banco relacional principal, acessado pelo backend por Spring Data JPA.

Flyway será utilizado para versionar alterações no esquema. Migrações devem ser incrementais e mantidas no repositório.

Diretrizes:
- não depender de criação automática do esquema em produção;
- evitar alterações manuais não registradas;
- definir índices e restrições com base nas consultas e regras reais;
- manter integridade referencial;
- não incluir dados pessoais reais em seeds ou exemplos versionados.

O modelo detalhado será definido em `DATA_MODEL.md`.

## 10. Integração com IA

A integração com IA ficará no backend. O frontend nunca deve receber chaves secretas do provedor.

Diretrizes:
- isolar a comunicação com o provedor;
- não espalhar chamadas específicas do fornecedor pelos módulos de domínio;
- validar e tratar saídas estruturadas;
- lidar com indisponibilidade, timeout e respostas inválidas;
- não permitir que uma resposta livre do modelo determine sozinha a pontuação;
- manter regras centrais testáveis sem chamadas externas;
- não registrar chaves ou conteúdo sensível desnecessariamente.

O fluxo de extração, comparação, evidências, cálculo e recomendações será definido em `AI_DESIGN.md`.

## 11. Processamento e armazenamento de arquivos

O sistema aceitará currículos em PDF. O backend será responsável por validar o arquivo e coordenar o processamento. As informações extraídas deverão ser revisadas pelo usuário antes de serem confirmadas no perfil.

A tecnologia de armazenamento ainda está pendente e deverá considerar:
- isolamento por usuário;
- acesso privado;
- validação de tipo e tamanho;
- nomes internos que não dependam do nome original;
- retenção e exclusão;
- possibilidade de migrar do ambiente local para armazenamento de objetos em produção.

Não expor arquivos privados por URLs públicas permanentes.

## 12. Ambiente local e Docker Compose

Docker Compose será utilizado inicialmente para subir PostgreSQL e outros serviços de infraestrutura quando necessário.

Durante o desenvolvimento:
- Next.js será executado localmente;
- Spring Boot será executado localmente;
- PostgreSQL será executado em contêiner;
- dados do PostgreSQL serão persistidos em volume nomeado;
- configurações serão fornecidas por variáveis de ambiente.

Estrutura de referência:

```text
VagasMatch/
├── frontend/
├── backend/
├── docs/
├── docker/
├── docker-compose.yml
├── .env.example
└── README.md
```

A estrutura real poderá ser ajustada ao criar o repositório. Não criar diretórios sem finalidade.

### 12.1 Segredos e configuração

- Versionar `.env.example` com nomes e exemplos não secretos.
- Não versionar `.env` com credenciais reais.
- Não colocar chaves de IA no frontend.
- Não utilizar senhas padrão em ambientes públicos.
- Documentar como iniciar e parar os serviços.

O volume local não substitui uma estratégia de backup de produção.

## 13. Estratégia de evolução

### Fase 1 — Portfólio

Prioridades:
- fluxo principal funcional;
- ambiente reproduzível;
- configuração por variáveis de ambiente;
- autenticação e autorização;
- tratamento de erros;
- testes automatizados das regras importantes;
- deploy demonstrável;
- documentação de execução.

### Fase 2 — SaaS lançável

Antes de receber usuários reais, avaliar e implementar:
- armazenamento privado de documentos;
- política de retenção e exclusão;
- backups e recuperação;
- monitoramento e observabilidade;
- controle de custos e limites de uso de IA;
- gestão de segredos;
- reforço de segurança;
- recuperação de conta;
- adequação à LGPD;
- estratégia de disponibilidade e suporte;
- pagamentos, se exigidos pelo modelo comercial.

A primeira fase deve facilitar essa evolução, mas não simular infraestrutura de grande escala sem necessidade.

## 14. Testes e qualidade

### Backend

- testes unitários das regras de negócio;
- testes de integração para persistência e endpoints relevantes;
- Testcontainers quando for necessário testar com PostgreSQL real;
- testes de autorização e isolamento entre usuários;
- testes de falhas e respostas inválidas de integrações externas.

### Frontend

- testes de componentes e comportamentos críticos;
- validação dos fluxos principais;
- testes de integração ou ponta a ponta quando apropriado;
- verificação de responsividade e acessibilidade.

Os testes não devem depender de chaves reais ou chamadas pagas a provedores de IA.

## 15. Decisões pendentes

Não inventar as seguintes decisões durante a implementação:

1. Versões exatas de Java, Spring Boot, Node.js e Next.js.
2. Hospedagem de frontend, backend e banco na fase de portfólio.
3. Provedor e modelo de IA.
4. Biblioteca de extração de texto de PDF.
5. Tecnologia de armazenamento de arquivos.
6. Domínios e topologia de frontend/backend em produção.
7. Política de retenção e exclusão de documentos.
8. Ferramenta de documentação da API.
9. Estratégia de logs, métricas e monitoramento.
10. Necessidade futura de processamento assíncrono para análises demoradas.

## 16. Regras para ferramentas de programação assistida

Ferramentas como Codex devem:
- ler este documento e os documentos de produto antes de implementar;
- respeitar os limites e responsabilidades dos módulos;
- não introduzir microsserviços ou arquitetura multiagente sem decisão explícita;
- não adicionar dependências sem justificar a necessidade;
- não alterar contratos ou regras de negócio silenciosamente;
- não inventar decisões marcadas como pendentes;
- criar testes para regras de negócio e correções relevantes;
- executar verificações apropriadas e informar exatamente o que foi executado;
- não afirmar que uma funcionalidade está concluída sem verificar seu funcionamento.

## 17. Relação com os demais documentos

- `PRODUCT.md`: visão, posicionamento e escopo do produto.
- `UX_DESIGN.md`: experiência, navegação e identidade visual.
- `REQUIREMENTS.md`: requisitos e regras de negócio.
- `DATA_MODEL.md`: entidades, atributos, relacionamentos e restrições.
- `AI_DESIGN.md`: pipeline de IA, contratos, avaliação e confiabilidade.

Em caso de conflito entre documentos, identificar a divergência e solicitar uma decisão. Não escolher silenciosamente uma interpretação.
