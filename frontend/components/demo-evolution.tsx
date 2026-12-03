"use client";
import { useEffect, useState } from "react";
import { getCurrentUser } from "../lib/api";

export function DemoEvolution() {
  const [isDemo, setIsDemo] = useState(false);
  useEffect(() => { getCurrentUser().then((user) => setIsDemo(user.email === "demo@vagasmatch.local")).catch(() => setIsDemo(false)); }, []);
  if (!isDemo) return null;
  return <section className="demo-evolution"><div className="demo-evolution-heading"><div><p className="eyebrow">Demonstração guiada</p><h2>Do currículo genérico a uma apresentação com evidências.</h2></div><span>Perfil demo</span></div><div className="before-after"><article className="resume-version resume-before"><span className="version-label">Antes</span><h3>Desenvolvedora</h3><p>Experiência com tecnologia e sistemas. Atuação em projetos diversos.</p><div className="resume-tags"><span>Java</span><span>Projetos</span></div><small>Informação verdadeira, mas genérica e difícil de avaliar.</small></article><div className="evolution-arrow">→</div><article className="resume-version resume-after"><span className="version-label">Depois da sugestão</span><h3>Desenvolvedora Backend Java</h3><p>Desenvolvimento de APIs REST com Java e Spring Boot, integração com PostgreSQL e colaboração com produto para transformar necessidades em entregas.</p><div className="resume-tags"><span>Java</span><span>Spring Boot</span><span>APIs REST</span><span>PostgreSQL</span></div><small>Mais contexto, evidência e clareza — sem inventar experiência.</small></article></div><p className="demo-note">Este exemplo é demonstrativo: a sugestão organiza informações reais do perfil e não cria competências novas.</p></section>;
}
