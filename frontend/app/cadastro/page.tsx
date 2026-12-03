import Link from "next/link";

import { AuthForm } from "../../components/auth-form";

export default function RegisterPage() {
  return <main className="auth-page"><div className="auth-card"><Link className="brand" href="/">Vagas<span>Match</span></Link><p className="eyebrow">Comece por você</p><h1>Construa uma apresentação profissional mais clara.</h1><p className="auth-description">Crie sua conta para comparar seu perfil com oportunidades reais e descobrir próximos passos.</p><AuthForm mode="register" /><p className="auth-switch">Já tem uma conta? <Link href="/login">Entrar</Link></p></div></main>;
}
