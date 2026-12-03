# VagasMatch — Plano de Desenvolvimento

## Objetivo da primeira versão

Construir um MVP demonstrável em que uma pessoa autenticada possa confirmar seu perfil, informar uma vaga e receber uma análise explicável de alinhamento, sem prometer probabilidade de contratação.

## Fases

### 1. Fundação do projeto

- estruturar frontend Next.js + TypeScript;
- estruturar backend Spring Boot como monólito modular;
- adicionar PostgreSQL e configuração local por Docker Compose;
- definir convenções de ambiente, validação, erros e testes;
- criar a landing page pública e o shell inicial da aplicação.

**Conclusão:** os projetos iniciam localmente, têm configurações separadas por ambiente e a landing page apresenta a proposta do produto sem exigir autenticação.

### 2. Acesso e perfil

- cadastro, login, logout e sessão baseada em cookie HttpOnly;
- perfil profissional principal;
- preenchimento manual e edição;
- DTOs, validação, autorização por proprietário e migrations.

**Conclusão:** usuário autenticado consegue criar e editar apenas o próprio perfil.

### 3. Currículo e vaga

- criação de versão de currículo a partir do perfil;
- upload de PDF com limites configuráveis e estado de processamento;
- extração isolada atrás de uma abstração;
- revisão e confirmação dos dados extraídos;
- inserção e persistência da descrição da vaga.

**Conclusão:** as entradas manual e por PDF alimentam a mesma estrutura, e nada extraído é tratado como confirmado antes da revisão.

### 4. Análise explicável

- representar requisitos e evidências;
- implementar uma primeira estratégia determinística e testável;
- versionar os critérios usados no resultado;
- integrar IA somente como apoio opcional à extração/interpretação;
- apresentar pontos fortes, lacunas e recomendações honestas.

**Conclusão:** cada resultado aponta para requisitos e evidências do contexto original, sem depender de uma porcentagem livre gerada por LLM.

### 5. Histórico e acabamento do MVP

- consulta das análises do próprio usuário;
- estados de carregamento, erro, vazio e sucesso;
- acessibilidade e responsividade;
- testes de segurança, regras de negócio e contrato;
- documentação de execução e decisões aprovadas.

**Conclusão:** o fluxo principal completo funciona localmente e é demonstrável.

## Decisões que permanecem pendentes

Não serão preenchidas por suposição durante a implementação: pesos e limiares da compatibilidade, limites definitivos do PDF, campos finais do perfil, profundidade do editor e histórico, provedor de IA, retenção de dados e infraestrutura de produção.

## Primeiro incremento técnico

Criar a estrutura inicial do frontend e uma landing page responsiva com a jornada aprovada, CTA para cadastro e linguagem de desenvolvimento profissional. O próximo incremento deve criar o esqueleto do backend e do banco antes de conectar formulários reais.
