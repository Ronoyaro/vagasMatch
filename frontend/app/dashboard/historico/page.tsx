import { AnalysisHistory } from "../../../components/analysis-history";
import { DemoEvolution } from "../../../components/demo-evolution";
import { DashboardSidebar } from "../../../components/dashboard-sidebar";

export default function HistoryPage() {
  return <main className="dashboard-page"><div className="dashboard-layout"><DashboardSidebar /><div className="dashboard-main"><section className="dashboard-content shell history-page-content"><p className="eyebrow">Memória da sua evolução</p><h1>Histórico de análises.</h1><p>Reveja seus resultados, entenda os padrões e acompanhe como sua apresentação profissional pode ficar mais clara.</p><DemoEvolution /><AnalysisHistory /></section></div></div></main>;
}
