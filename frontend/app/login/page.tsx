import Link from "next/link";

import { AuthForm } from "../../components/auth-form";

export default function LoginPage() {
  return <main className="auth-page"><div className="auth-card"><Link className="brand" href="/">Vagas<span>Match</span></Link><p className="eyebrow">Bem-vindo de volta</p><h1>Continue sua evolução profissional.</h1><p className="auth-description">Entre para analisar uma vaga e entender melhor como apresentar suas experiências.</p><AuthForm mode="login" /><p className="auth-switch">Ainda não tem uma conta? <Link href="/cadastro">Criar cadastro</Link></p></div></main>;
}
