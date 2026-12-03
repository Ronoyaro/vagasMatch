"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";
import { SessionIndicator } from "./session-indicator";

export function DashboardSidebar() {
  const pathname = usePathname();
  const overviewActive = pathname === "/dashboard";
  const historyActive = pathname.startsWith("/dashboard/historico");
  return <aside className="dashboard-sidebar"><Link className="brand sidebar-brand" href="/">Vagas<span>Match</span></Link><div className="sidebar-context"><span className="sidebar-context-dot" />Área do candidato</div><nav className="sidebar-menu" aria-label="Navegação do dashboard"><Link className={overviewActive ? "sidebar-link active" : "sidebar-link"} href="/dashboard"><span className="sidebar-icon">⌂</span>Visão geral</Link><Link className={historyActive ? "sidebar-link active" : "sidebar-link"} href="/dashboard/historico"><span className="sidebar-icon">↗</span>Histórico de análises</Link></nav><div className="sidebar-bottom"><SessionIndicator /><p className="sidebar-help">Use o menu para voltar ao seu espaço ou rever análises anteriores.</p></div></aside>;
}
