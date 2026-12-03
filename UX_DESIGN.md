# VagasMatch — UX Design

## 1. Direção de experiência

O VagasMatch deve oferecer uma experiência moderna, minimalista, didática e consistente. A interface deve transmitir confiança e ajudar o usuário a entender o que fazer em cada etapa.

A prioridade é a clareza do fluxo, não a quantidade de elementos visuais. Evitar telas carregadas, painéis com excesso de indicadores e funcionalidades que disputem a atenção do usuário.

## 2. Direção visual definida

- **Estilo:** moderno e minimalista.
- **Referências de linguagem visual:** produtos SaaS como Linear, Vercel e Stripe, usadas apenas como referências de qualidade e organização — não para copiar interfaces.
- **Tipografia:** Geist ou Inter são opções de implementação; a escolha final deve respeitar a identidade já definida.
- **Layout:** hierarquia clara, alinhamento consistente e espaçamento generoso.
- **Superfícies:** bordas discretas e sombras sutis, apenas quando ajudarem a separar níveis de conteúdo.
- **Animações:** microinterações funcionais, rápidas e discretas.
- **Responsividade:** a experiência deve funcionar bem em telas menores, sem simplesmente comprimir o layout desktop.

## 3. Identidade da marca

O nome, a personalidade, a paleta de cores e as regras de aplicação das cores já foram definidos pelo responsável pelo produto.

**Regra obrigatória:** não redefinir, substituir ou propor uma nova identidade visual sem solicitação explícita. Antes da implementação, consultar as definições de marca existentes e reproduzi-las fielmente.

O posicionamento deve comunicar desenvolvimento e evolução profissional. Evitar apresentar o VagasMatch como apenas um “verificador de currículo”.

## 4. Cores semânticas da análise

A interface de análise deve respeitar a semântica definida:

- **Vermelho:** compatibilidade baixa.
- **Amarelo:** compatibilidade intermediária.
- **Azul:** compatibilidade excelente.

Essas cores são usadas para comunicar o estado da análise. Não devem ser aplicadas indiscriminadamente a elementos decorativos.

Os limites numéricos de cada faixa ainda precisam ser definidos e validados. Não codificar faixas arbitrárias como regra de negócio sem aprovação.

A cor nunca deve ser o único meio de comunicar um estado. Sempre incluir texto, rótulo ou outro indicador acessível.

## 5. Princípios de UX

- Uma ação principal claramente identificável por etapa.
- Textos curtos, objetivos e sem jargões desnecessários.
- Instruções contextuais junto aos campos e resultados.
- Estados de carregamento, sucesso, erro e ausência de dados bem definidos.
- Explicações próximas aos indicadores que as originam.
- Recomendações acompanhadas de contexto e evidências.
- O usuário deve revisar informações extraídas automaticamente.
- Nenhuma sugestão deve ser aplicada silenciosamente ao currículo.
- Evitar gráficos complexos quando um indicador simples e uma explicação forem suficientes.

## 6. Jornada de entrada apresentada na landing page

A landing page deve explicar o funcionamento do produto em quatro etapas, preservando a formulação aprovada:

1. **Tenho uma vaga-alvo**
2. **Preciso dimensionar minhas chances**
3. **Construo ou aprimoro**
4. **Tenho o meu feedback de retorno**

O feedback é produzido pelo VagasMatch, e não por empresas ou recrutadores.

### Recurso explicativo

Foi considerada a inclusão de uma explicação visual curta da jornada na landing page, com duração aproximada de 10 a 15 segundos.

A implementação ainda precisa ser decidida: animação leve em CSS/SVG ou vídeo curto. Priorizar carregamento rápido, acessibilidade, boa experiência em dispositivos móveis e respeito à preferência por movimento reduzido. Não adicionar mídia pesada sem necessidade.

## 7. Estrutura de navegação e áreas

A proposta é manter poucas áreas e evitar fragmentar a jornada em muitas telas.

### 7.1 Landing page

Objetivos:
- apresentar a proposta de valor;
- explicar a jornada em quatro etapas;
- demonstrar como o produto ajuda no desenvolvimento profissional;
- direcionar o visitante para cadastro ou acesso.

A chamada principal deve levar ao cadastro, pois foi definida a exigência de autenticação antes de iniciar uma análise.

### 7.2 Acesso e cadastro

- permitir criar uma conta e entrar;
- explicar de forma breve por que a conta é necessária;
- não iniciar análise antes da autenticação.

### 7.3 Área de análise

Concentrar, sempre que possível, a entrada da vaga e a preparação do perfil em um fluxo guiado.

O usuário deve poder:
- inserir a descrição da vaga;
- enviar um currículo PDF ou preencher o perfil manualmente;
- revisar e corrigir as informações extraídas;
- confirmar os dados antes da análise.

As duas formas de entrada devem alimentar o mesmo perfil profissional estruturado.

### 7.4 Resultado e aprimoramento

Apresentar em uma mesma área, quando a organização visual permitir:
- visão geral da compatibilidade estimada;
- pontos fortes identificados;
- requisitos não encontrados ou com evidência insuficiente;
- recomendações priorizadas;
- ações para aprimorar a apresentação do currículo;
- feedback final da plataforma.

Não criar uma tela separada para cada pequena informação. A organização deve permitir leitura progressiva: primeiro o resumo, depois as evidências e, por fim, as ações recomendadas.

### 7.5 Histórico

O histórico pode ser uma área simples para consultar análises anteriores. A necessidade e o nível de detalhe devem ser validados antes de ampliar o escopo.

## 8. Apresentação da compatibilidade

Nunca exibir uma porcentagem isolada.

Toda pontuação deve informar:
- o que está sendo medido;
- quais dimensões foram consideradas;
- quais evidências do perfil sustentam o resultado;
- quais requisitos não foram encontrados;
- quais informações precisam de confirmação do usuário.

Distinguir pelo menos os seguintes estados de evidência:
- **Encontrado e evidenciado:** há informação explícita no currículo/perfil.
- **Evidência fraca ou incompleta:** existe informação relacionada, mas ela não demonstra claramente o requisito.
- **Não encontrado no currículo:** a informação não foi localizada; isso não prova que o usuário não possua a competência.
- **Confirmado pelo usuário:** o usuário declara possuir a competência, mas ela pode ainda não estar bem apresentada no currículo.

A interface deve ajudar o usuário a transformar competências reais em evidências claras, sem inventar qualificações.

## 9. Componentes reutilizáveis

A implementação deve manter uma biblioteca coerente de componentes. Componentes candidatos:

- indicador de compatibilidade;
- indicador de requisito/competência;
- cartão de análise;
- cartão de recomendação;
- etapa de progresso;
- campo de descrição da vaga;
- componente de upload e estado do arquivo;
- formulário de perfil profissional;
- bloco de evidência encontrado;
- estado vazio, erro e carregamento.

Os componentes devem usar tokens compartilhados de cor, tipografia, espaçamento, borda e raio. Evitar estilos isolados e divergentes por página.

## 10. Acessibilidade e comportamento

- garantir contraste adequado;
- oferecer rótulos visíveis ou associados aos campos;
- permitir navegação por teclado;
- destacar foco;
- não depender exclusivamente de cor;
- respeitar `prefers-reduced-motion`;
- informar erros próximos ao campo correspondente;
- preservar os dados preenchidos em caso de erro recuperável;
- apresentar mensagens compreensíveis durante upload, extração e análise.

## 11. Critérios de qualidade visual

Uma tela não deve ser considerada pronta apenas porque está funcional.

Verificar:
- hierarquia visual;
- consistência com a identidade existente;
- alinhamento e espaçamento;
- comportamento responsivo;
- legibilidade;
- estados de interação;
- acessibilidade;
- ausência de elementos redundantes;
- coerência com as demais telas.

Não usar gradientes, glassmorphism, dark mode ou animações apenas por serem tendências. Cada escolha deve servir à marca ou à usabilidade.
