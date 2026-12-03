# API_CONTRACT.md

## 1. Objetivo

Este documento define o contrato inicial de comunicação entre o frontend Next.js e o backend Spring Boot do VagasMatch.

O contrato é a referência compartilhada para implementação e integração. Frontend e backend devem respeitar os endpoints, formatos e regras definidos aqui. Decisões ainda não fechadas estão explicitamente marcadas como **PENDENTE**; não devem ser inventadas pelo Codex.

## 2. Princípios

- API REST com payloads JSON.
- Prefixo versionado: `/api/v1`.
- Comunicação via HTTPS em produção.
- Datas e horários em ISO 8601, preferencialmente UTC nas respostas.
- Identificadores opacos (UUID recomendado; confirmar no modelo de dados).
- Validação e autorização sempre no backend.
- O frontend nunca recebe credenciais de provedores de IA.
- Respostas não devem expor entidades JPA diretamente; usar DTOs.
- Não retornar dados pessoais ou recursos pertencentes a outro usuário.
- Contratos devem ser testáveis sem chamadas reais a provedores de IA.

## 3. Convenções HTTP

| Método | Uso |
|---|---|
| `GET` | Consultar recursos |
| `POST` | Criar recursos ou executar operações |
| `PUT` | Substituir/atualizar integralmente um recurso editável |
| `PATCH` | Atualização parcial, somente quando necessária |
| `DELETE` | Remover um recurso, quando a regra de negócio permitir |

Códigos comuns:

- `200 OK`: consulta ou operação concluída.
- `201 Created`: recurso criado.
- `204 No Content`: operação concluída sem corpo de resposta.
- `400 Bad Request`: payload inválido ou parâmetros malformados.
- `401 Unauthorized`: usuário não autenticado.
- `403 Forbidden`: usuário autenticado sem permissão.
- `404 Not Found`: recurso inexistente ou não acessível ao usuário.
- `409 Conflict`: conflito com o estado atual do recurso.
- `413 Content Too Large`: arquivo excede o limite permitido.
- `415 Unsupported Media Type`: tipo de arquivo/conteúdo não aceito.
- `422 Unprocessable Content`: solicitação válida estruturalmente, mas incompatível com regras de negócio.
- `429 Too Many Requests`: limite de uso excedido, quando essa política for implementada.
- `500 Internal Server Error`: falha inesperada.

Não usar `200` para representar erros de negócio.

## 4. Formato padrão de erro

Formato recomendado para erros:

```json
{
  "type": "VALIDATION_ERROR",
  "title": "A solicitação contém dados inválidos.",
  "status": 400,
  "detail": "Revise os campos informados.",
  "instance": "/api/v1/profile",
  "fieldErrors": [
    {
      "field": "email",
      "message": "Informe um endereço de e-mail válido."
    }
  ],
  "traceId": "identificador-de-rastreio"
}
```

Regras:

- `type`: código estável e legível por máquina.
- `title`: resumo curto.
- `status`: status HTTP.
- `detail`: explicação segura para o usuário.
- `instance`: caminho da requisição.
- `fieldErrors`: opcional, para erros associados a campos.
- `traceId`: opcional, para suporte e diagnóstico.

Nunca devolver stack traces, SQL, segredos, tokens, prompts internos ou detalhes sensíveis do provedor de IA.

## 5. Autenticação e sessão

A autenticação será baseada em sessão do servidor, conforme definido em `ARCHITECTURE.md`.

- Cookie de sessão `HttpOnly`.
- `Secure` em produção.
- Política `SameSite` definida conforme a topologia real de deploy.
- Proteção CSRF nas operações que alteram estado.
- CORS restrito às origens autorizadas.
- Não armazenar credenciais de sessão em `localStorage`.
- Endpoints de perfil, currículo, vaga e análise exigem autenticação.
- O backend identifica o usuário pela sessão; o cliente não escolhe o proprietário do recurso enviando `userId`.

### Endpoints de autenticação

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| `POST` | `/api/v1/auth/register` | Criar conta | Público |
| `POST` | `/api/v1/auth/login` | Iniciar sessão | Público |
| `POST` | `/api/v1/auth/logout` | Encerrar sessão | Autenticado |
| `GET` | `/api/v1/auth/me` | Consultar usuário atual | Autenticado |

Os campos exatos de cadastro/login, política de confirmação de e-mail, recuperação de senha e limites contra tentativas indevidas permanecem **PENDENTES**.

## 6. Recursos e endpoints

Os endpoints abaixo definem o escopo inicial. Os campos detalhados dos DTOs devem ser alinhados ao `DATA_MODEL.md` antes da implementação.

### 6.1 Perfil profissional

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| `GET` | `/api/v1/profile` | Consultar perfil do usuário atual | Autenticado |
| `PUT` | `/api/v1/profile` | Criar ou atualizar perfil do usuário atual | Autenticado |

O perfil pode conter informações profissionais estruturadas, como experiências, formação e habilidades. A estrutura exata e os campos obrigatórios devem seguir `DATA_MODEL.md`.

### 6.2 Currículos

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| `GET` | `/api/v1/resumes` | Listar currículos do usuário atual | Autenticado |
| `POST` | `/api/v1/resumes` | Criar currículo a partir de dados estruturados | Autenticado |
| `POST` | `/api/v1/resumes/upload` | Enviar arquivo PDF para extração | Autenticado |
| `GET` | `/api/v1/resumes/{resumeId}` | Consultar currículo e dados extraídos | Autenticado |

Regras:

- O backend valida tamanho, extensão e conteúdo real do arquivo; não confiar apenas no `Content-Type` enviado pelo cliente.
- O limite máximo do arquivo é **PENDENTE**.
- A estratégia de armazenamento é **PENDENTE**.
- A extração não deve ser tratada como confirmação dos dados: o usuário precisa revisar e confirmar as informações extraídas.
- Falhas de extração devem ser comunicadas sem perder o arquivo ou os dados já fornecidos, conforme a estratégia de persistência definida.
- O acesso ao currículo deve sempre ser limitado ao proprietário.

A atualização de currículo, exclusão, exportação e versionamento explícito são **PENDENTES**.

### 6.3 Vagas

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| `POST` | `/api/v1/jobs` | Cadastrar uma vaga-alvo | Autenticado |
| `GET` | `/api/v1/jobs` | Listar vagas do usuário atual | Autenticado |
| `GET` | `/api/v1/jobs/{jobId}` | Consultar vaga | Autenticado |

A origem da descrição da vaga no MVP será informada pelo usuário. Importação automática por URL ou integração com plataformas de emprego não faz parte do contrato inicial.

Atualização e exclusão de vagas são **PENDENTES**.

### 6.4 Análises

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| `POST` | `/api/v1/analyses` | Executar análise síncrona | Autenticado |
| `GET` | `/api/v1/analyses` | Listar análises do usuário atual | Autenticado |
| `GET` | `/api/v1/analyses/{analysisId}` | Consultar resultado persistido | Autenticado |

#### Solicitação de análise

O cliente informa os identificadores da versão do currículo e da vaga que deseja comparar. O backend valida se ambos pertencem ao usuário autenticado.

Formato ilustrativo — nomes e campos finais devem ser confirmados com `DATA_MODEL.md`:

```json
{
  "resumeId": "uuid-do-curriculo",
  "jobId": "uuid-da-vaga"
}
```

#### Processamento síncrono

1. Validar sessão, payload e propriedade dos recursos.
2. Validar se o currículo está em estado utilizável e se os dados foram revisados/confirmados quando aplicável.
3. Criar o registro da análise.
4. Executar a orquestração da análise no backend.
5. Persistir resultado, requisitos, evidências e recomendações.
6. Retornar a representação final da análise.

A resposta de sucesso deve ser `200 OK` ou `201 Created`, conforme a decisão de persistência/criação adotada na implementação. **Preferência recomendada: `201 Created`**, pois a solicitação cria um recurso de análise.

Se o processamento falhar, o backend deve preservar um estado de falha rastreável para a análise, quando ela já tiver sido criada. O cliente deve receber uma mensagem segura e um identificador que permita consultar o estado, se essa estratégia for adotada. O desenho exato dos estados e do tratamento de falhas é **PENDENTE**.

O processamento síncrono não deve fazer o frontend depender de detalhes do provedor de IA.

#### Resultado da análise

A resposta deve representar, no mínimo, os seguintes conceitos:

- Identificador e data da análise.
- Currículo e vaga utilizados.
- Compatibilidade estimada, se houver dados suficientes.
- Requisitos identificados na vaga.
- Classificação das evidências no currículo.
- Pontos fortes.
- Lacunas ou pontos que merecem atenção.
- Recomendações de melhoria.

Formato ilustrativo, não definitivo:

```json
{
  "id": "uuid-da-analise",
  "status": "COMPLETED",
  "createdAt": "2026-11-03T13:00:00Z",
  "compatibility": {
    "score": 78,
    "label": "MEDIUM"
  },
  "requirements": [
    {
      "description": "Experiência com Java",
      "evidenceStatus": "FOUND",
      "evidence": "Experiência profissional descrita no currículo"
    },
    {
      "description": "Conhecimento em Docker",
      "evidenceStatus": "NOT_FOUND_IN_RESUME",
      "evidence": null
    }
  ],
  "recommendations": [
    {
      "title": "Detalhar projetos com Docker",
      "description": "Se você possui essa experiência, inclua um exemplo concreto no currículo."
    }
  ]
}
```

Este exemplo serve apenas para comunicar a forma geral do resultado. O score, os rótulos, os estados e a estrutura final precisam ser definidos antes da implementação. Não adotar o valor `78`, o rótulo `MEDIUM` ou qualquer limiar como regra de negócio.

## 7. Semântica das evidências

A análise deve distinguir claramente:

- `FOUND`: há evidência explícita no currículo.
- `PARTIAL`: há evidência relacionada, mas incompleta ou pouco específica.
- `NOT_FOUND_IN_RESUME`: o currículo não apresenta evidência identificável.
- `USER_CONFIRMED_NOT_IN_RESUME`: o usuário confirmou a competência, mas ela ainda não está representada no currículo.

A ausência de uma informação no currículo não prova que o usuário não possui aquela competência. A interface e as recomendações devem preservar essa distinção.

Os identificadores acima são propostas de nomenclatura e devem ser harmonizados com `DATA_MODEL.md`.

## 8. Paginação e ordenação

Listagens devem prever paginação para evitar respostas ilimitadas.

Formato recomendado de consulta:

`GET /api/v1/analyses?page=0&size=20&sort=createdAt,desc`

Formato ilustrativo de resposta:

```json
{
  "content": [],
  "page": 0,
  "size": 20,
  "totalElements": 0,
  "totalPages": 0
}
```

O padrão definitivo de paginação e os limites máximos de `size` são **PENDENTES**.

## 9. Regras de propriedade e segurança

- Toda consulta ou alteração de recurso privado deve validar a propriedade no backend.
- Não confiar em `userId` enviado pelo frontend.
- Retornar `404` para recursos inexistentes ou que não pertençam ao usuário, evitando revelar sua existência.
- Validar entrada no limite da API e novamente nas regras de domínio quando necessário.
- Limitar tamanho e tipo dos arquivos enviados.
- Não registrar conteúdo integral de currículos, dados pessoais, cookies, tokens ou segredos em logs.
- Proteger operações mutáveis contra CSRF.
- Não permitir que o frontend envie instruções internas, chaves ou configurações privilegiadas do provedor de IA.

## 10. Responsabilidades de implementação

### Frontend (Next.js)

- Consumir somente os endpoints documentados.
- Enviar e apresentar DTOs, sem depender de entidades internas do backend.
- Tratar estados de carregamento, sucesso e erro.
- Não calcular ou modificar o resultado oficial da análise.
- Não armazenar segredos do backend ou de provedores de IA.

### Backend (Spring Boot)

- Expor os endpoints REST.
- Autenticar e autorizar solicitações.
- Validar payloads e propriedade dos recursos.
- Orquestrar casos de uso nos serviços.
- Persistir dados via repositórios.
- Isolar extração de PDF e integração com IA por interfaces/componentes próprios.
- Retornar DTOs e erros padronizados.

## 11. Testes mínimos do contrato

- Cadastro, login, logout e consulta da sessão.
- Requisições protegidas sem sessão retornam `401`.
- Usuário não acessa perfil, currículo, vaga ou análise de outro usuário.
- Payloads inválidos retornam erro padronizado.
- Upload rejeita arquivo inválido ou acima do limite configurado.
- Análise bem-sucedida persiste e retorna o resultado.
- Falha no processamento é tratada sem expor detalhes internos.
- Resultado persistido pode ser consultado posteriormente.
- Testes de análise usam implementação simulada do provedor de IA; não exigem chamadas externas.

## 12. Decisões pendentes

Não inventar nem fixar sem decisão explícita:

1. Campos definitivos dos DTOs de cadastro, perfil, currículo, vaga e análise.
2. Identificadores UUID ou outra estratégia.
3. Estados e transições de currículo e análise.
4. Limite e estratégia de armazenamento de PDFs.
5. Biblioteca e estratégia de extração de PDF.
6. Provedor/modelo de IA e formato interno de saída.
7. Fórmula, faixas e rótulos de compatibilidade.
8. Paginação padrão e limites.
9. Política de confirmação de e-mail e recuperação de senha.
10. Política de retenção, exclusão e exportação de dados.
11. Estratégia de timeout e tratamento de falhas no processamento síncrono.
12. Se o endpoint de análise retorna imediatamente o resultado completo ou uma resposta de estado em casos excepcionais.

## 13. Instruções para o Codex

Antes de implementar a API:

1. Ler `PRODUCT.md`, `UX_DESIGN.md`, `REQUIREMENTS.md`, `ARCHITECTURE.md` e `DATA_MODEL.md`.
2. Tratar este documento como contrato entre frontend e backend.
3. Conferir consistência entre os documentos e apontar conflitos antes de criar estruturas divergentes.
4. Não inventar campos, regras de negócio, estados, limites ou decisões marcadas como pendentes.
5. Implementar o MVP de forma incremental, com testes.
6. Não criar microserviços, filas ou processamento assíncrono no MVP.
7. Manter controllers finos, serviços responsáveis pelos casos de uso e DTOs separados das entidades.
8. Não acoplar regras de negócio a um provedor específico de IA.
9. Atualizar este documento quando uma decisão for aprovada; não alterar silenciosamente o contrato.
