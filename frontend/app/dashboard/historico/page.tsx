import Link from "next/link";
import { AnalysisHistory } from "../../../components/analysis-history";
import { DemoEvolution } from "../../../components/demo-evolution";
import { SessionIndicator } from "../../../components/session-indicator";

export default function HistoryPage() {
  return <main className="dashboard-page"><nav className="nav shell"><Link className="brand" href="/">Vagas<span>Match</span></Link><div className="dashboard-nav"><Link className="dashboard-label dashboard-history-link" href="/dashboard">Voltar ao espaço de análise</Link><SessionIndicator /></div></nav><section className="dashboard-content shell history-page-content"><p className="eyebrow">Memória da sua evolução</p><h1>Histórico de análises.</h1><p>Reveja seus resultados, entenda os padrões e acompanhe como sua apresentação profissional pode ficar mais clara.</p><DemoEvolution /><AnalysisHistory /></section></main>;
}
