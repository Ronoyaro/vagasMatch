# VagasMatch — Product Definition

## 1. Visão do produto

O **VagasMatch** é uma plataforma que ajuda pessoas a se prepararem melhor para processos seletivos, aprimorando a forma como apresentam suas experiências, competências e qualificações.

O produto não deve ser comunicado apenas como um analisador de currículos. Sua proposta é impulsionar o desenvolvimento profissional do usuário, ajudando-o a compreender como seu perfil se relaciona com oportunidades reais e como pode se posicionar melhor em processos seletivos futuros.

## 2. Problema que queremos resolver

Candidatos frequentemente têm dificuldade para:
- entender o que uma vaga realmente exige;
- identificar quais requisitos já estão demonstrados em seu currículo;
- perceber quais competências não estão suficientemente evidenciadas;
- adaptar a apresentação de sua experiência a uma oportunidade;
- transformar uma análise em melhorias práticas no currículo.

O VagasMatch deve tornar esse processo mais claro, orientado e didático.

## 3. Proposta de valor

Ajudar o usuário a:
1. compreender os requisitos de uma vaga;
2. avaliar a compatibilidade entre a vaga e as informações de seu perfil;
3. reconhecer pontos fortes e lacunas de apresentação;
4. aprimorar ou construir a apresentação de seu currículo;
5. receber um retorno claro da própria plataforma sobre o resultado e os próximos passos.

A plataforma deve incentivar melhorias verdadeiras e verificáveis. Não deve sugerir que o usuário invente experiências, habilidades, certificações ou qualificações.

## 4. Público inicial

O público inicial ainda precisa ser validado. A hipótese de partida são pessoas em início ou transição de carreira, como estudantes, recém-formados e profissionais que desejam melhorar sua apresentação em processos seletivos.

Essa hipótese não deve ser tratada como uma decisão definitiva de segmentação.

## 5. Princípios do produto

- **Clareza:** explicar resultados em linguagem acessível.
- **Didática:** orientar o usuário durante o fluxo, sem exigir que ele conheça termos técnicos de recrutamento ou ATS.
- **Utilidade prática:** toda análise deve levar a recomendações acionáveis.
- **Transparência:** explicar o que foi identificado no currículo e o que não foi encontrado.
- **Integridade:** nunca recomendar a inclusão de informações que não correspondam à realidade do candidato.
- **Autonomia:** o usuário decide quais sugestões aceitar e quais alterações realizar.
- **Evolução:** apresentar o produto como apoio ao desenvolvimento profissional, não como uma promessa de contratação.

## 6. Jornada principal do usuário

A comunicação inicial do produto deve apresentar a jornada em quatro etapas:

1. **Tenho uma vaga-alvo** — o usuário informa a oportunidade que deseja avaliar.
2. **Preciso dimensionar minhas chances** — a plataforma compara os requisitos da vaga com as informações disponíveis no perfil e no currículo.
3. **Construo ou aprimoro** — o usuário recebe orientações e pode melhorar a forma como apresenta suas qualificações.
4. **Tenho o meu feedback de retorno** — a plataforma apresenta o resultado da análise e explica os pontos fortes, lacunas e oportunidades de melhoria.

> “Feedback de retorno” significa o feedback produzido pelo próprio VagasMatch. Não significa retorno de recrutadores ou empregadores.

## 7. Entrada de dados: modelo híbrido

O usuário poderá iniciar de duas formas:

- **Enviar currículo existente:** fazer upload de um arquivo PDF para extração das informações.
- **Preencher manualmente:** inserir suas informações profissionais em um formulário guiado.

As duas opções devem alimentar o mesmo perfil profissional estruturado. O perfil será a fonte central de informações usada nas análises e nas melhorias do currículo.

A extração automática deve ser apresentada como uma etapa que precisa de revisão. O usuário deve poder corrigir informações interpretadas incorretamente antes de utilizá-las.

## 8. Escopo inicial do produto

O escopo inicial deve se concentrar na experiência principal de análise e aprimoramento de currículo:

- cadastro e autenticação obrigatórios antes de iniciar uma análise;
- criação e manutenção de um perfil profissional;
- envio de currículo em PDF;
- preenchimento manual das informações profissionais;
- inserção da descrição de uma vaga;
- análise comparativa entre vaga e perfil/currículo;
- apresentação de compatibilidade estimada, evidências, pontos fortes e lacunas;
- recomendações para aprimorar a apresentação do perfil;
- feedback final produzido pela plataforma.

A experiência de construção ou aprimoramento deve ser simples e coerente com a jornada. Não transformar o primeiro lançamento em um editor avançado de documentos sem validar essa necessidade.

## 9. Fora do escopo inicial

Não incluir no MVP, salvo decisão posterior explícita:

- candidatura automática em vagas;
- envio automático de currículos;
- integração com LinkedIn ou portais de emprego;
- acompanhamento completo de candidaturas;
- feedback de recrutadores ou empregadores;
- simulador de entrevistas;
- geração avançada de cartas de apresentação;
- arquitetura multiagente;
- microsserviços;
- funcionalidades complexas de RAG;
- pagamentos e planos comerciais antes da validação do produto.

## 10. Promessas e limites

O VagasMatch não deve:
- prometer aprovação em processos seletivos;
- afirmar que calcula a pontuação real de um ATS específico;
- apresentar uma porcentagem como probabilidade de contratação;
- tratar ausência de uma palavra no currículo como prova de que o candidato não possui a competência;
- incentivar o usuário a inserir qualificações que não possui.

A compatibilidade deve ser descrita como uma **estimativa explicável de alinhamento entre os requisitos informados na vaga e as evidências encontradas no perfil/currículo**.

## 11. Indicadores de sucesso a validar

Os indicadores finais dependem da validação com usuários. Métricas iniciais possíveis:
- percentual de usuários que concluem o fluxo de análise;
- percentual de currículos extraídos que são revisados e confirmados;
- percentual de usuários que aplicam ao menos uma recomendação;
- avaliação de clareza e utilidade do feedback;
- taxa de retorno para uma nova análise.

Não otimizar apenas para aumentar a pontuação exibida. O objetivo é melhorar a qualidade e a clareza da apresentação profissional.
