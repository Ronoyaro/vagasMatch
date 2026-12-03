# VagasMatch — Requisitos e Regras de Negócio

## 1. Objetivo

Este documento define os requisitos iniciais do VagasMatch, com foco em um MVP pequeno, funcional e coerente com a proposta de ajudar usuários a se posicionarem melhor em processos seletivos.

Os requisitos aqui descritos devem orientar o desenvolvimento. Decisões ainda não confirmadas estão marcadas como pendentes e não devem ser transformadas em regras definitivas por suposição.

## 2. Requisitos funcionais

### RF-01 — Cadastro e autenticação

O sistema deve permitir que o usuário crie uma conta e faça login.

**Regra:** a autenticação é obrigatória antes de iniciar uma análise.

**Critérios de aceite:**
- visitante não autenticado consegue conhecer o produto;
- visitante pode acessar cadastro e login;
- análise não pode ser iniciada sem autenticação;
- após autenticar, o usuário consegue acessar o fluxo de análise.

### RF-02 — Perfil profissional

O sistema deve permitir que o usuário mantenha um perfil profissional estruturado.

O perfil poderá conter, conforme o escopo implementado:
- dados básicos necessários à apresentação profissional;
- formação acadêmica;
- experiências profissionais;
- projetos;
- competências técnicas e comportamentais;
- idiomas;
- cursos e certificações.

**Critérios de aceite:**
- usuário consegue inserir e editar informações;
- dados do perfil podem ser reutilizados em análises;
- campos opcionais não devem bloquear o fluxo sem justificativa;
- informações não confirmadas pela pessoa usuária não devem ser tratadas como fatos.

### RF-03 — Upload de currículo PDF

O sistema deve permitir o envio de um currículo em PDF.

**Critérios de aceite:**
- sistema valida o tipo e o tamanho do arquivo;
- sistema informa o progresso ou estado do processamento;
- sistema apresenta erro compreensível se o arquivo não puder ser processado;
- informações extraídas são apresentadas para revisão;
- o usuário pode corrigir os dados antes de confirmar o perfil.

Limites de tamanho, número de páginas e regras adicionais de arquivo ainda precisam ser definidos.

### RF-04 — Preenchimento manual

O sistema deve permitir que o usuário informe manualmente seus dados profissionais.

**Regra:** o preenchimento manual e a extração do PDF devem alimentar a mesma estrutura de perfil.

**Critérios de aceite:**
- usuário consegue preencher o perfil sem enviar PDF;
- campos são organizados em grupos compreensíveis;
- validações indicam como corrigir entradas inválidas;
- o usuário pode editar as informações posteriormente.

### RF-05 — Descrição da vaga

O sistema deve permitir que o usuário informe a descrição de uma oportunidade profissional.

**Critérios de aceite:**
- usuário consegue inserir o texto da vaga;
- sistema valida se há conteúdo suficiente para tentar a análise;
- sistema informa quando o texto está vazio ou insuficiente;
- o texto da vaga fica associado à análise correspondente.

A possibilidade de informar título, empresa, URL ou outros metadados é uma decisão posterior.

### RF-06 — Análise de compatibilidade

O sistema deve comparar os requisitos identificados na descrição da vaga com as informações do perfil/currículo.

O resultado é uma estimativa de alinhamento, não uma previsão de contratação nem a pontuação real de um ATS específico.

**Critérios de aceite:**
- análise considera requisitos extraídos da vaga;
- cada requisito recebe um estado de evidência justificável;
- sistema distingue ausência no currículo de ausência da competência;
- resultado inclui explicação e evidências;
- análise não depende exclusivamente de uma porcentagem gerada livremente por um LLM.

### RF-07 — Feedback e recomendações

O sistema deve apresentar feedback produzido pela própria plataforma.

**Critérios de aceite:**
- apresentar pontos fortes;
- apresentar lacunas ou requisitos sem evidência suficiente;
- sugerir melhorias específicas e acionáveis;
- explicar por que cada recomendação foi feita;
- não sugerir inventar ou exagerar qualificações;
- permitir que o usuário decida quais recomendações aplicar.

### RF-08 — Aprimoramento do currículo

O produto deve orientar o usuário a aprimorar a apresentação de suas informações profissionais.

O nível de edição documental disponível no MVP ainda precisa ser delimitado. Não presumir a necessidade de um editor visual avançado ou geração de PDF final sem decisão explícita.

**Critérios de aceite para qualquer funcionalidade de edição implementada:**
- alterações devem ser revisáveis pelo usuário;
- informações originais devem ser preservadas ou recuperáveis;
- sugestões não podem adicionar experiências ou competências não confirmadas;
- o usuário deve aprovar alterações antes de considerá-las parte de seu perfil/currículo.

### RF-09 — Histórico de análises

O histórico é uma funcionalidade proposta, mas sua inclusão e profundidade no primeiro MVP ainda precisam ser confirmadas.

Se incluído:
- usuário deve consultar somente suas próprias análises;
- cada análise deve preservar o contexto necessário para interpretar o resultado;
- análises antigas não devem ser alteradas silenciosamente por mudanças futuras no algoritmo.

## 3. Regras de negócio

### RN-01 — Autenticação obrigatória

Somente usuários autenticados podem iniciar uma análise.

### RN-02 — Perfil único como fonte de dados

O PDF extraído e o formulário manual devem resultar em uma estrutura de perfil profissional comum. Não criar dois mecanismos de análise independentes.

### RN-03 — Revisão da extração

Dados extraídos automaticamente devem ser tratados como sugestões até que o usuário os revise e confirme.

### RN-04 — Compatibilidade estimada

A compatibilidade representa o alinhamento entre requisitos da vaga e evidências presentes no perfil/currículo. Não representa probabilidade de contratação.

### RN-05 — Evidência não é posse da competência

A ausência de uma competência no documento não significa que o usuário não a possua. A interface e a lógica devem distinguir:
- requisito evidenciado;
- requisito parcialmente evidenciado;
- requisito não encontrado;
- competência confirmada pelo usuário, mas ainda não demonstrada adequadamente no documento.

### RN-06 — Resultado explicável

Todo indicador relevante deve poder ser relacionado a requisitos, informações do perfil e critérios de análise.

### RN-07 — Integridade das recomendações

O sistema não deve recomendar a criação de experiências, certificações, resultados ou competências fictícias.

### RN-08 — Cores de compatibilidade

A semântica visual definida é:
- vermelho: baixa;
- amarelo: intermediária;
- azul: excelente.

Os intervalos numéricos correspondentes permanecem pendentes de definição e validação.

### RN-09 — Feedback da plataforma

O feedback exibido é produzido pelo VagasMatch. Não representar esse retorno como avaliação de recrutador, empresa ou sistema externo.

## 4. Requisitos não funcionais

### RNF-01 — Usabilidade

O fluxo deve ser didático, com poucas etapas e linguagem acessível.

### RNF-02 — Consistência visual

Todas as telas devem seguir a identidade visual já definida e os padrões documentados em `UX_DESIGN.md`.

### RNF-03 — Responsividade

As principais jornadas devem funcionar em desktop e dispositivos móveis.

### RNF-04 — Segurança e privacidade

Currículos e perfis contêm dados pessoais. O sistema deve aplicar controles de acesso, proteger dados em trânsito e em repouso conforme a arquitetura escolhida, evitar exposição de arquivos e não registrar conteúdo sensível desnecessariamente em logs.

### RNF-05 — Confiabilidade

Falhas de extração ou indisponibilidade do provedor de IA devem gerar mensagens claras e permitir recuperação quando possível.

### RNF-06 — Testabilidade

Regras de negócio e cálculo de compatibilidade devem ser testáveis sem depender de chamadas reais a um LLM.

### RNF-07 — Manutenibilidade

Preferir uma aplicação modular e simples. Evitar abstrações e infraestrutura desnecessárias para o MVP.

## 5. Diretrizes para a análise

Não enviar apenas o currículo e a descrição da vaga a um LLM e solicitar uma porcentagem arbitrária.

A análise deve seguir um fluxo controlado:
1. extrair informações do currículo e da vaga;
2. estruturar requisitos e evidências;
3. normalizar termos com cuidado, sem tratar competências apenas relacionadas como equivalentes;
4. comparar requisitos com o perfil;
5. classificar a evidência de cada requisito;
6. calcular indicadores por critérios definidos e versionados;
7. usar IA para apoiar extração, interpretação e explicação, com validação das saídas;
8. apresentar o resultado com justificativas.

Os pesos, dimensões e intervalos do cálculo ainda precisam de especificação e validação. Não inventar esses parâmetros durante a implementação.

## 6. Fora do escopo do MVP

- candidatura automática;
- envio de currículo para empresas;
- integração com portais de emprego;
- feedback de recrutadores;
- simulador de entrevistas;
- sistema completo de acompanhamento de candidaturas;
- arquitetura multiagente;
- microsserviços;
- RAG complexo;
- cobrança e planos pagos.

## 7. Pendências que exigem decisão

1. Definição dos pesos e dimensões do cálculo de compatibilidade.
2. Limites numéricos das faixas baixa, intermediária e excelente.
3. Limites de tamanho e páginas para PDF.
4. Campos obrigatórios e opcionais do perfil.
5. Profundidade do editor/construtor de currículo no MVP.
6. Inclusão e formato do histórico no primeiro lançamento.
7. Escolha do mecanismo de animação explicativa da landing page.
8. Público inicial prioritário, a validar com usuários.
9. Política de retenção e exclusão de currículos e dados pessoais.

## 8. Critério geral de conclusão do MVP

O MVP estará funcional quando um usuário autenticado conseguir:
1. criar ou preencher seu perfil profissional, por PDF ou manualmente;
2. revisar e confirmar as informações;
3. inserir uma descrição de vaga;
4. executar uma análise de compatibilidade estimada;
5. entender os pontos fortes, lacunas e limitações do resultado;
6. receber recomendações úteis e verdadeiras para aprimorar sua apresentação profissional.

A conclusão técnica também exige testes das regras centrais, tratamento de erros e verificação dos controles de acesso aos dados.
