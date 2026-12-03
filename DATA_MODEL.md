# DATA_MODEL.md — VagasMatch

## 1. Objetivo
Definir o modelo conceitual inicial do VagasMatch para sustentar o fluxo principal: manter informações profissionais, criar versões de currículo, cadastrar uma vaga-alvo e gerar uma análise explicável de compatibilidade.

Este documento orienta o MVP. Não determina prematuramente tipos de coluna, nomes definitivos de tabelas ou tecnologia de armazenamento de arquivos.

## 2. Princípios
- Preservar a relação entre cada análise, a vaga analisada e a versão exata do currículo utilizada.
- Tratar o perfil profissional como a fonte estruturada de informações do usuário.
- Permitir várias versões de currículo direcionadas a oportunidades diferentes.
- Não sobrescrever dados históricos usados em análises anteriores.
- Diferenciar informações declaradas pelo usuário de evidências presentes no currículo.
- Não interpretar ausência de evidência como prova de ausência de competência.
- Manter o modelo simples, sem abstrações sem necessidade comprovada.

## 3. Entidades

### User
Representa a conta autenticada e é responsável pelo perfil, currículos, vagas e análises do usuário. Dados profissionais não devem ser armazenados diretamente na entidade de autenticação.

### ProfessionalProfile
Representa as informações profissionais estruturadas do usuário: experiências, formação, habilidades, cursos, certificações, idiomas e projetos, conforme o escopo do formulário.

Relação inicial: um `User` possui um `ProfessionalProfile` principal.

A estrutura detalhada dos grupos deve acompanhar os requisitos reais. Evitar substituir dados estruturados por um único campo de texto genérico quando houver necessidade de análise por categoria.

### Resume
Representa uma versão específica de currículo.

Responsabilidades:
- Identificar a versão usada em uma análise.
- Registrar a origem (upload ou preenchimento manual).
- Referenciar o arquivo original ou gerado, quando aplicável.
- Preservar o conteúdo efetivamente usado na análise.

Relação inicial: um `ProfessionalProfile` pode possuir vários `Resume`.

Cada versão deve ser um retrato consistente dos dados usados naquele momento. Edições posteriores não podem alterar silenciosamente o conteúdo associado a uma análise anterior. Estratégia de armazenamento do PDF e duplicação dos dados do perfil ficam para decisão de implementação.

### Job
Representa uma vaga-alvo informada pelo usuário. Pode armazenar descrição, título, empresa e contexto disponível.

Relação inicial: um `User` pode cadastrar várias `Job`. Não presumir integração com plataformas de emprego no MVP.

### Analysis
Representa uma execução de análise e referencia o `User`, a versão exata de `Resume` e a `Job` utilizada.

Armazena o resultado consolidado e metadados necessários, como estado e data. O resultado deve permanecer histórico: alterações posteriores no perfil, currículo ou vaga não podem modificar uma análise já realizada.

A análise é uma estimativa explicável de alinhamento entre requisitos da vaga e evidências disponíveis no currículo. Não representa a pontuação real de um ATS nem uma probabilidade de contratação.

### AnalysisRequirement
Representa um requisito identificado na vaga e sua avaliação em relação ao currículo analisado.

Deve distinguir estados conceituais como:
- Evidência encontrada.
- Evidência parcial ou fraca.
- Não encontrado no currículo.
- Confirmado pelo usuário, mas ainda não representado no currículo.

A nomenclatura técnica final será definida na implementação. “Não encontrado” não significa que o usuário não possui a competência.

Cada registro pertence a uma `Analysis`.

### Recommendation
Representa uma sugestão de melhoria derivada de uma análise. Deve explicar a sugestão e pode estar associada a um requisito específico.

Cada recomendação pertence a uma `Analysis`; a associação a `AnalysisRequirement` pode ser opcional.

As sugestões devem ajudar a apresentar experiências e competências reais com clareza. Nunca recomendar inventar experiências, habilidades, certificações, resultados ou qualificações.

## 4. Relacionamentos conceituais
- `User` 1 — 1 `ProfessionalProfile`
- `ProfessionalProfile` 1 — N `Resume`
- `User` 1 — N `Job`
- `User` 1 — N `Analysis`
- `Resume` 1 — N `Analysis`
- `Job` 1 — N `Analysis`
- `Analysis` 1 — N `AnalysisRequirement`
- `Analysis` 1 — N `Recommendation`
- `AnalysisRequirement` 1 — N `Recommendation` (opcional)

Cada `Analysis` referencia exatamente uma versão de currículo e uma vaga.

## 5. Fluxo principal
1. O usuário cria uma conta e autentica-se.
2. Preenche o perfil ou envia um currículo em PDF.
3. Se houver extração, os dados são apresentados para revisão e confirmação do usuário.
4. O sistema cria uma versão de `Resume` com os dados confirmados.
5. O usuário informa ou cadastra uma `Job`.
6. O sistema cria uma `Analysis` vinculada à versão de currículo e à vaga selecionadas.
7. O processo identifica requisitos e avalia as evidências disponíveis.
8. O sistema registra `AnalysisRequirement` e `Recommendation`.
9. O usuário consulta o resultado e pode criar outra versão para uma oportunidade futura.

## 6. Integridade e histórico
- Não alterar uma versão de currículo de modo que modifique o contexto de análises anteriores.
- Não alterar uma vaga de modo que modifique o contexto de análises anteriores.
- Edições devem gerar nova versão ou novo registro, conforme a estratégia de versionamento implementada.
- Cada análise deve manter referências consistentes aos dados efetivamente avaliados.
- Exclusão e retenção de dados pessoais devem respeitar a política de privacidade e os requisitos legais; a política detalhada permanece pendente.

## 7. Fora do escopo
Não definir antecipadamente:
- Esquema SQL completo ou tipos de coluna.
- Biblioteca de parsing de PDF.
- Provedor ou modelo de IA.
- Serviço de armazenamento de arquivos.
- Editor avançado e exportação de currículos.
- Integrações com plataformas de emprego.
- Pagamentos ou funcionalidades premium.
- Regras numéricas e faixas de pontuação.

Essas decisões devem ser tomadas quando houver requisitos suficientes.

## 8. Orientações para o Codex
- Leia `PRODUCT.md`, `REQUIREMENTS.md`, `UX_DESIGN.md` e `ARCHITECTURE.md` antes de implementar.
- Use este documento como modelo conceitual, sem criar abstrações desnecessárias.
- Implemente somente campos e relacionamentos necessários aos requisitos atuais.
- Mantenha regras de domínio no backend; não exponha entidades JPA diretamente pela API.
- Use DTOs para entrada e saída da API.
- Crie migrations com Flyway.
- Teste que análises permaneçam associadas à versão original do currículo e à vaga original.
- Não invente thresholds, políticas de retenção ou decisões marcadas como pendentes.
