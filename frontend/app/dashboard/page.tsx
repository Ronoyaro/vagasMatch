import { ProfileForm } from "../../components/profile-form";
import { JobForm } from "../../components/job-form";
import { AnalysisForm } from "../../components/analysis-form";
import { DashboardSidebar } from "../../components/dashboard-sidebar";

export default function DashboardPage() {
  return <main className="dashboard-page"><div className="dashboard-layout"><DashboardSidebar /><div className="dashboard-main"><section className="dashboard-content shell"><p className="eyebrow">Seu espaço de evolução</p><h1>Entenda como sua experiência conversa com cada oportunidade.</h1><p>Organize seu perfil, compare vagas reais e transforme o resultado em próximos passos claros.</p><ProfileForm /><JobForm /><AnalysisForm /></section></div></div></main>;
}
