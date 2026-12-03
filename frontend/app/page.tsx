const journey = [
  {
    number: "01",
    title: "Tenho uma vaga-alvo",
    description: "Comece pela oportunidade que você quer entender melhor.",
  },
  {
    number: "02",
    title: "Dimensiono meu alinhamento",
    description: "Compare os requisitos da vaga com as evidências do seu perfil.",
  },
  {
    number: "03",
    title: "Construo ou aprimoro",
    description: "Descubra como apresentar melhor experiências e competências reais.",
  },
  {
    number: "04",
    title: "Recebo meu feedback",
    description: "Tenha um retorno claro da plataforma sobre próximos passos.",
  },
];

export default function Home() {
  return (
    <main>
      <nav className="nav shell" aria-label="Navegação principal">
        <a className="brand" href="/" aria-label="VagasMatch início">
          Vagas<span>Match</span>
        </a>
        <div className="nav-actions">
          <a className="text-link" href="#como-funciona">Como funciona</a>
          <a className="button button-secondary" href="/login">Entrar</a>
        </div>
      </nav>

      <section className="hero shell">
        <div className="hero-copy">
          <p className="eyebrow">Seu próximo passo profissional começa aqui</p>
          <h1>Apresente o que você sabe fazer com mais clareza.</h1>
          <p className="hero-description">
            O VagasMatch ajuda você a entender como seu perfil se relaciona com uma vaga e a transformar experiências reais em uma apresentação mais forte.
          </p>
          <div className="hero-actions">
            <a className="button button-primary" href="/cadastro">Criar minha conta <span aria-hidden="true">↗</span></a>
            <a className="text-link" href="#como-funciona">Conhecer a jornada <span aria-hidden="true">↓</span></a>
          </div>
          <p className="disclaimer">Uma estimativa explicável de alinhamento — não uma promessa de contratação.</p>
        </div>
        <div className="hero-panel" aria-label="Resumo ilustrativo de uma análise">
          <div className="panel-topline"><span>ANÁLISE DE ALINHAMENTO</span><span className="status-dot">● pronta</span></div>
          <div className="match-score"><strong>Seu perfil</strong><span>e a vaga estão em diálogo</span></div>
          <div className="evidence-list">
            <div><span className="evidence-marker evidence-blue" />Experiência em gestão de projetos <b>Evidenciada</b></div>
            <div><span className="evidence-marker evidence-yellow" />Comunicação com stakeholders <b>Evidência parcial</b></div>
            <div><span className="evidence-marker evidence-red" />Ferramentas específicas <b>Não encontrada</b></div>
          </div>
          <div className="panel-footer">Veja o contexto por trás de cada sinal →</div>
        </div>
      </section>

      <section className="journey shell" id="como-funciona">
        <div className="section-heading"><p className="eyebrow">Uma jornada guiada</p><h2>Da vaga que chamou sua atenção ao próximo passo.</h2></div>
        <div className="journey-grid">
          {journey.map((step) => <article className="journey-card" key={step.number}><span className="step-number">{step.number}</span><h3>{step.title}</h3><p>{step.description}</p></article>)}
        </div>
      </section>

      <footer className="footer shell"><span className="brand">Vagas<span>Match</span></span><span>Desenvolvimento profissional com clareza.</span></footer>
    </main>
  );
}
