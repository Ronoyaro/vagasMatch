# VagasMatch — Visão Geral do Projeto

## Resumo

**VagasMatch** é uma aplicação web voltada ao desenvolvimento profissional. Seu objetivo é ajudar pessoas a compreenderem o alinhamento entre suas experiências/competências e uma vaga-alvo, identificar como essas informações aparecem no currículo e aprimorar sua apresentação profissional.

O produto não deve ser posicionado apenas como um analisador de currículos. A proposta é apoiar a evolução profissional e preparar melhor o usuário para processos seletivos futuros.

## Problema

Pessoas frequentemente têm dificuldade para entender quais requisitos de uma vaga estão demonstrados em seus currículos, quais informações estão pouco claras e como melhorar a apresentação de experiências e competências reais.

## Proposta de valor

O VagasMatch compara uma vaga-alvo com as informações profissionais e a versão de currículo selecionada, apresenta uma estimativa explicável de alinhamento e oferece recomendações práticas de melhoria.

A análise não representa a pontuação real de um ATS específico nem uma probabilidade de contratação. A ausência de evidência no currículo não significa que a pessoa não possua determinada competência.

## Jornada principal

1. **Tenho uma vaga-alvo** — o usuário informa a descrição da oportunidade.
2. **Preciso dimensionar minhas chances** — o sistema analisa o alinhamento entre requisitos e evidências disponíveis.
3. **Construo ou aprimoro** — o usuário informa ou melhora seu perfil/currículo.
4. **Tenho o meu feedback de retorno** — a própria plataforma apresenta pontos fortes, lacunas e recomendações. Não se trata de feedback de recrutador ou empresa.

A autenticação é obrigatória antes de iniciar uma análise.

## Entrada de dados

O modelo é híbrido:
- upload de currículo em PDF, com extração dos dados;
- preenchimento manual do perfil profissional.

Ambos os caminhos devem alimentar uma estrutura profissional comum. Informações extraídas automaticamente precisam ser revisadas e confirmadas pelo usuário.

## Escopo do MVP

- Cadastro, login e sessão autenticada.
- Perfil profissional estruturado.
- Upload de PDF e revisão dos dados extraídos.
- Preenchimento manual.
- Cadastro/inserção da descrição da vaga.
- Análise explicável de compatibilidade.
- Pontos fortes, lacunas e recomendações de melhoria.
- Histórico básico, cuja profundidade deve respeitar o que está confirmado nos documentos.

O editor avançado de currículo, exportação sofisticada, integrações com plataformas de emprego, pagamentos, rastreador de candidaturas, simulador de entrevistas e funcionalidades premium não fazem parte do núcleo inicial definido.

## Direção visual e UX

Direção escolhida: SaaS moderno e minimalista, com hierarquia tipográfica clara, espaçamento generoso, componentes consistentes e responsividade. Linear, Vercel e Stripe são referências de linguagem visual, não modelos a copiar.

A identidade e a paleta da marca já foram definidas pelo responsável pelo projeto. Não reabrir nem substituir essas decisões. Para a análise, a semântica de cores estabelecida é vermelho para baixa compatibilidade, amarelo para intermediária e azul para excelente. Os intervalos numéricos ainda não foram definidos.

## Stack e arquitetura

- **Frontend:** Next.js + TypeScript, estrutura convencional do Next.js.
- **Backend:** Java + Spring Boot, organizado como monólito modular por domínio.
- **API:** REST/JSON, prefixo `/api/v1`.
- **Banco:** PostgreSQL.
- **Persistência:** Spring Data JPA.
- **Migrações:** Flyway.
- **Segurança:** Spring Security e autenticação baseada em sessão, cookie HttpOnly, CSRF e CORS restrito.
- **Ambiente local:** Docker Compose para PostgreSQL e serviços de infraestrutura necessários. Frontend e backend podem rodar localmente pelas IDEs/terminais durante o desenvolvimento.
- **IA:** integração apenas no backend, isolada por abstrações; chaves nunca chegam ao frontend.
- **Análises no MVP:** processamento síncrono.

## Modelo conceitual de dados

- `User`: conta autenticada.
- `ProfessionalProfile`: perfil profissional principal do usuário.
- `Resume`: versão específica de currículo, proveniente de upload ou preenchimento manual.
- `Job`: vaga-alvo.
- `Analysis`: análise vinculada ao usuário, à versão exata do currículo e à vaga.
- `AnalysisRequirement`: requisito da vaga e estado das evidências encontradas.
- `Recommendation`: sugestão derivada da análise.

Uma análise deve preservar o contexto do currículo e da vaga usados naquele momento. Alterações posteriores não podem modificar silenciosamente resultados históricos.

## Estratégia de evolução

**Fase 1 — Portfólio:** construir um produto funcional, bem apresentado, demonstrável e implantável, com escopo controlado.

**Fase 2 — SaaS lançável:** evoluir a partir de necessidades reais, reforçando segurança, privacidade/LGPD, observabilidade, backups, limites de uso, custos, recuperação e infraestrutura. Não antecipar microserviços, filas ou arquitetura distribuída sem necessidade comprovada.

## Princípio central

Construir um core pequeno, coerente, testável e apresentável, sem sacrificar a possibilidade de evolução. Evitar overengineering e decisões técnicas prematuras.
