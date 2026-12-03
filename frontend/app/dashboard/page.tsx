import Link from "next/link";
import { ProfileForm } from "../../components/profile-form";
import { JobForm } from "../../components/job-form";
import { AnalysisForm } from "../../components/analysis-form";
import { SessionIndicator } from "../../components/session-indicator";

export default function DashboardPage() {
  return <main className="dashboard-page"><nav className="nav shell"><Link className="brand" href="/">Vagas<span>Match</span></Link><div className="dashboard-nav"><span className="dashboard-label">Área de análise</span><SessionIndicator /></div></nav><section className="dashboard-content shell"><p className="eyebrow">Primeiro passo</p><h1>Vamos começar pelo que você já sabe fazer.</h1><p>Seu perfil será a base para comparar experiências reais com as oportunidades que você quer alcançar.</p><ProfileForm /><JobForm /><AnalysisForm /></section></main>;
}
