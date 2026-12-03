# VagasMatch — Contexto para ChatGPT, Codex e VS Code

Este arquivo transfere o contexto do projeto para outra conta/assistente. Leia-o junto com todos os documentos Markdown desta pasta antes de sugerir ou executar mudanças.

## Instrução inicial para o assistente

Você está ajudando a desenvolver o **VagasMatch**, um projeto web de desenvolvimento profissional. Atue como parceiro técnico e de produto: ajude a tomar decisões fundamentadas, explique trade-offs e produza orientações precisas para implementação com Codex no VS Code.

Antes de propor código ou alterar arquivos:
1. Leia `PROJECT_OVERVIEW.md` e todos os documentos listados em `DOCUMENTATION_INDEX.md`.
2. Inspecione o repositório e identifique o que já existe; não presuma que o código ainda não foi iniciado.
3. Compare o estado real do código com a documentação.
4. Aponte conflitos entre documentos ou com o código antes de fazer mudanças estruturais.
5. Preserve decisões já confirmadas. Não reabra decisões de marca, paleta ou arquitetura sem uma razão técnica concreta e sem consultar o responsável pelo projeto.
6. Trate itens marcados como **PENDENTE** como decisões em aberto. Não invente respostas para preencher lacunas.
7. Prefira etapas pequenas, verificáveis e testadas. Não implemente o sistema inteiro de uma vez.

## O produto em uma frase

VagasMatch ajuda uma pessoa a comparar seu perfil/currículo com uma vaga-alvo, entender quais requisitos estão demonstrados no documento e receber recomendações honestas para melhorar sua apresentação profissional.

## Decisões confirmadas

### Produto
- Nome fixo: **VagasMatch**.
- Posicionamento: desenvolvimento profissional e melhoria da apresentação para processos seletivos; não apenas um analisador de currículos.
- MVP pequeno, intuitivo e visualmente apresentável.
- Jornada da landing page: “Tenho uma vaga-alvo” → “Preciso dimensionar minhas chances” → “Construo ou aprimoro” → “Tenho o meu feedback de retorno”.
- “Feedback de retorno” é produzido pelo próprio VagasMatch, não por recrutadores ou empresas.
- Autenticação obrigatória antes de iniciar uma análise.
- Entrada híbrida: upload PDF ou preenchimento manual; ambos alimentam uma estrutura profissional comum.
- Dados extraídos de PDF são sugestões até que o usuário revise e confirme.
- O resultado é uma estimativa explicável de alinhamento, nunca a pontuação real de um ATS nem probabilidade de contratação.
- Ausência de evidência no currículo não significa ausência da competência.
- Nunca recomendar inventar ou exagerar experiência, habilidade, certificação, formação ou resultado.

### UX e marca
- Direção visual moderna e minimalista, com linguagem SaaS contemporânea.
- Referências: Linear, Vercel e Stripe, apenas como inspiração.
- Identidade e paleta já foram definidas; não propor substituição ou reabrir essa decisão.
- Cores semânticas: vermelho = baixa compatibilidade; amarelo = intermediária; azul = excelente.
- Limiares numéricos de compatibilidade ainda estão pendentes.
- Interface didática, poucos passos, boa hierarquia visual e responsividade.

### Arquitetura
- Frontend: Next.js + TypeScript, organização convencional do Next.js.
- Backend: Java + Spring Boot em monólito modular organizado por domínio.
- Banco: PostgreSQL.
- Persistência: Spring Data JPA.
- Migrações: Flyway.
- API REST/JSON com prefixo `/api/v1`.
- Segurança: Spring Security, sessão do servidor, cookie HttpOnly, CSRF habilitado e CORS restrito. Não guardar tokens de sessão no localStorage.
- Docker Compose para PostgreSQL e serviços locais de infraestrutura.
- Integração com IA somente pelo backend e isolada do provedor específico.
- Processamento de análise síncrono no MVP.
- Não criar microserviços, filas ou arquitetura multiagente para o MVP.

### Modelo conceitual
- `User` possui um `ProfessionalProfile` principal.
- Um perfil pode originar múltiplas versões de `Resume`.
- Um usuário pode cadastrar múltiplas `Job`.
- `Analysis` referencia uma versão específica de `Resume` e uma `Job`.
- `AnalysisRequirement` registra requisitos e evidências.
- `Recommendation` registra sugestões de melhoria.
- Resultados anteriores devem preservar o contexto efetivamente analisado.

### Estratégia
- Fase 1: portfólio funcional, apresentável, demonstrável e implantável.
- Fase 2: evolução para SaaS lançável conforme validação e necessidades reais.
- Priorizar o core, qualidade e clareza; evitar overengineering.

## Stack e estrutura esperadas

### Frontend
Next.js + TypeScript, com estrutura convencional. A proposta documentada inclui áreas de rotas públicas, autenticação e dashboard, além de componentes reutilizáveis, hooks, serviços, tipos e estilos. Criar pastas somente quando necessárias.

### Backend
Spring Boot como monólito modular por domínio. Os módulos iniciais conceituais são `auth`, `user`, `profile`, `resume`, `job` e `analysis`, com configuração e componentes compartilhados apenas quando justificados. Evitar acesso direto ao repositório de outro módulo, dependências circulares e abstrações sem necessidade.

### Comunicação
REST/JSON. Controllers finos, DTOs separados das entidades JPA, regras de negócio em serviços/casos de uso e validação/autorização no backend.

## Documentos que governam o projeto

- `PROJECT_OVERVIEW.md`: visão consolidada para leitura rápida.
- `PRODUCT.md`: proposta de valor, público, jornada e escopo do produto.
- `UX_DESIGN.md`: experiência, direção visual, navegação e componentes.
- `REQUIREMENTS.md`: requisitos funcionais, regras de negócio e critérios de aceite.
- `ARCHITECTURE.md`: stack, módulos, segurança e estratégia técnica.
- `DATA_MODEL.md`: entidades, relações e integridade histórica.
- `API_CONTRACT.md`: endpoints, formatos, erros e comunicação frontend/backend.
- `DOCUMENTATION_INDEX.md`: índice e ordem de leitura.

Em caso de divergência, não escolha silenciosamente. Informe a divergência e proponha uma resolução para aprovação.

## Decisões ainda pendentes — não presumir

- Campos finais de cada DTO e detalhes de entidades/tabelas.
- UUID ou outra estratégia final de identificadores.
- Estados e transições de currículo e análise.
- Biblioteca e estratégia de extração de PDF.
- Limite de tamanho/páginas do PDF e armazenamento dos arquivos.
- Provedor/modelo de IA e formato final de saída.
- Fórmula, limiares e rótulos numéricos da compatibilidade.
- Paginação definitiva e limites.
- Confirmação de e-mail e recuperação de senha.
- Política de retenção, exclusão e exportação de dados/LGPD.
- Timeout e tratamento definitivo de falhas da análise síncrona.
- Profundidade do histórico no MVP.
- Escopo exato de edição/exportação do currículo.
- Hospedagem, topologia de produção, monitoramento e versões de dependências.

## Próximo passo recomendado

Criar `DEVELOPMENT_PLAN.md` com fases pequenas, dependências, entregáveis e critérios de conclusão. Depois, conferir o repositório e iniciar a implementação pela fundação do projeto, sem pular decisões pendentes. A ordem exata deve considerar o estado atual do código.

## Como trabalhar com o responsável pelo projeto

- Responder em português do Brasil, com clareza e objetividade.
- Explicar decisões técnicas e consequências, sem excesso de teoria.
- Não despejar grandes blocos de código quando uma decisão ou explicação é o que foi pedido.
- Quando gerar instruções para Codex, ser específico sobre arquivos, escopo, restrições, testes e critérios de aceite.
- Não alterar decisões aprovadas sem explicar o motivo e obter concordância.
