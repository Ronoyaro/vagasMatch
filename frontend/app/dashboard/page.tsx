import Link from "next/link";
import { ProfileForm } from "../../components/profile-form";
import { JobForm } from "../../components/job-form";
import { AnalysisForm } from "../../components/analysis-form";
import { SessionIndicator } from "../../components/session-indicator";

export default function DashboardPage() {
  return <main className="dashboard-page"><nav className="nav shell"><Link className="brand" href="/">Vagas<span>Match</span></Link><div className="dashboard-nav"><Link className="dashboard-label dashboard-history-link" href="/dashboard/historico">Histórico</Link><SessionIndicator /></div></nav><section className="dashboard-content shell"><p className="eyebrow">Seu espaço de evolução</p><h1>Entenda como sua experiência conversa com cada oportunidade.</h1><p>Organize seu perfil, compare vagas reais e transforme o resultado em próximos passos claros.</p><ProfileForm /><JobForm /><AnalysisForm /></section></main>;
}
