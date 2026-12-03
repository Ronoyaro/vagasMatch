"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";

import { getCurrentUser, logout, type CurrentUser } from "../lib/api";

export function SessionIndicator() {
  const router = useRouter();
  const [user, setUser] = useState<CurrentUser | null>(null);
  const [loading, setLoading] = useState(true);
  const [isLoggingOut, setIsLoggingOut] = useState(false);

  useEffect(() => {
    getCurrentUser().then(setUser).catch(() => setUser(null)).finally(() => setLoading(false));
  }, []);

  async function handleLogout() {
    setIsLoggingOut(true);
    try { await logout(); router.push("/"); router.refresh(); }
    finally { setIsLoggingOut(false); }
  }

  if (loading) return <span className="session-indicator session-loading">Verificando sessão…</span>;
  if (!user) return <span className="session-indicator session-missing">Sessão não encontrada</span>;

  return <div className="session-area"><span className="session-indicator"><i aria-hidden="true" /> Sessão ativa</span><span className="session-email">{user.email}</span><button className="session-logout" type="button" onClick={handleLogout} disabled={isLoggingOut}>{isLoggingOut ? "Saindo…" : "Sair"}</button></div>;
}
