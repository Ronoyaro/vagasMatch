"use client";

import { FormEvent, useEffect, useState } from "react";
import { loadProfile, saveProfile, type Education, type Experience, type Profile } from "../lib/api";

const emptyExperience = (): Experience => ({ role: "", company: "", period: "", description: "" });
const emptyEducation = (): Education => ({ course: "", institution: "", period: "", details: "" });
const emptyProfile: Profile = { fullName: "", headline: "", summary: "", skills: [""], experiences: [], education: [] };
function normalizeProfile(data: Profile): Profile { return { ...data, fullName: data.fullName ?? "", headline: data.headline ?? "", summary: data.summary ?? "", skills: data.skills?.length ? data.skills.map((item) => item ?? "") : [""], experiences: (data.experiences ?? []).map((item) => ({ role: item.role ?? "", company: item.company ?? "", period: item.period ?? "", description: item.description ?? "" })), education: (data.education ?? []).map((item) => ({ course: item.course ?? "", institution: item.institution ?? "", period: item.period ?? "", details: item.details ?? "" })) }; }

export function ProfileForm() {
  const [profile, setProfile] = useState<Profile>(emptyProfile);
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");

  useEffect(() => { loadProfile().then((data) => setProfile(data ? normalizeProfile(data) : emptyProfile)).catch(() => setError("Faça login para acessar seu perfil.")).finally(() => setLoading(false)); }, []);
  function update(field: "fullName" | "headline" | "summary", value: string) { setProfile((current) => ({ ...current, [field]: value })); }
  function updateSkill(index: number, value: string) { setProfile((current) => ({ ...current, skills: current.skills.map((item, position) => position === index ? value : item) })); }
  function updateExperience(index: number, field: keyof Experience, value: string) { setProfile((current) => ({ ...current, experiences: current.experiences.map((item, position) => position === index ? { ...item, [field]: value } : item) })); }
  function updateEducation(index: number, field: keyof Education, value: string) { setProfile((current) => ({ ...current, education: current.education.map((item, position) => position === index ? { ...item, [field]: value } : item) })); }
  async function submit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault(); setSaving(true); setMessage(""); setError("");
    try { setProfile(normalizeProfile(await saveProfile({ ...profile, skills: profile.skills.filter((item) => item.trim()) }))); setMessage("Perfil salvo com sucesso."); }
    catch (submissionError) { setError(submissionError instanceof Error ? submissionError.message : "Não foi possível salvar o perfil."); }
    finally { setSaving(false); }
  }
  if (loading) return <p className="profile-state">Carregando seu perfil…</p>;
  return <form className="profile-form" onSubmit={submit}>
    <div className="profile-form-heading"><div><p className="eyebrow">Seu perfil profissional</p><h2>Conte sua trajetória com clareza.</h2></div><p>Separe cada informação para facilitar o entendimento e a análise.</p></div>
    <label>Nome completo<input required maxLength={160} value={profile.fullName} onChange={(event) => update("fullName", event.target.value)} /></label>
    <label>Como você se apresenta?<input maxLength={180} placeholder="Ex.: Desenvolvedor Java em transição de carreira" value={profile.headline} onChange={(event) => update("headline", event.target.value)} /></label>
    <label>Resumo profissional<textarea maxLength={4000} rows={4} placeholder="Fale brevemente sobre sua experiência e objetivos." value={profile.summary} onChange={(event) => update("summary", event.target.value)} /></label>
    <section className="repeatable-section"><div className="section-heading"><div><h3>Competências</h3><p className="form-helper">Adicione uma competência por campo. Ex.: Java, SQL, liderança.</p></div><button type="button" className="add-item-button" onClick={() => setProfile((current) => ({ ...current, skills: [...current.skills, ""] }))}>+ Adicionar competência</button></div><div className="repeatable-list">{profile.skills.map((skill, index) => <div className="inline-input-row" key={index}><input aria-label={`Competência ${index + 1}`} placeholder="Ex.: Java" value={skill} onChange={(event) => updateSkill(index, event.target.value)} />{profile.skills.length > 1 && <button type="button" className="remove-item-button" onClick={() => setProfile((current) => ({ ...current, skills: current.skills.filter((_, position) => position !== index) }))}>Remover</button>}</div>)}</div></section>
    <section className="repeatable-section"><div className="section-heading"><div><h3>Experiências</h3><p className="form-helper">Separe cargo, empresa, período e o que você realizou.</p></div><button type="button" className="add-item-button" onClick={() => setProfile((current) => ({ ...current, experiences: [...current.experiences, emptyExperience()] }))}>+ Adicionar experiência</button></div><div className="repeatable-list">{profile.experiences.map((item, index) => <div className="repeatable-card" key={index}><div className="card-heading"><strong>Experiência {index + 1}</strong><button type="button" className="remove-item-button" onClick={() => setProfile((current) => ({ ...current, experiences: current.experiences.filter((_, position) => position !== index) }))}>Remover</button></div><div className="repeatable-grid"><label>Cargo<input required maxLength={180} value={item.role} onChange={(event) => updateExperience(index, "role", event.target.value)} /></label><label>Empresa<input maxLength={180} value={item.company} onChange={(event) => updateExperience(index, "company", event.target.value)} /></label><label>Período<input placeholder="Ex.: jan/2022 – atual" maxLength={120} value={item.period} onChange={(event) => updateExperience(index, "period", event.target.value)} /></label></div><label>Atividades e resultados<textarea rows={3} maxLength={4000} value={item.description} onChange={(event) => updateExperience(index, "description", event.target.value)} /></label></div>)}</div></section>
    <section className="repeatable-section"><div className="section-heading"><div><h3>Formação</h3><p className="form-helper">Informe curso, instituição, período e detalhes relevantes.</p></div><button type="button" className="add-item-button" onClick={() => setProfile((current) => ({ ...current, education: [...current.education, emptyEducation()] }))}>+ Adicionar formação</button></div><div className="repeatable-list">{profile.education.map((item, index) => <div className="repeatable-card" key={index}><div className="card-heading"><strong>Formação {index + 1}</strong><button type="button" className="remove-item-button" onClick={() => setProfile((current) => ({ ...current, education: current.education.filter((_, position) => position !== index) }))}>Remover</button></div><div className="repeatable-grid"><label>Curso<input required maxLength={180} value={item.course} onChange={(event) => updateEducation(index, "course", event.target.value)} /></label><label>Instituição<input maxLength={180} value={item.institution} onChange={(event) => updateEducation(index, "institution", event.target.value)} /></label><label>Período<input placeholder="Ex.: 2020 – 2024" maxLength={120} value={item.period} onChange={(event) => updateEducation(index, "period", event.target.value)} /></label></div><label>Detalhes<textarea rows={3} maxLength={4000} value={item.details} onChange={(event) => updateEducation(index, "details", event.target.value)} /></label></div>)}</div></section>
    {error && <p className="form-error" role="alert">{error}</p>}{message && <p className="form-success" role="status">{message}</p>}<button className="button button-primary" type="submit" disabled={saving}>{saving ? "Salvando…" : "Salvar perfil"}</button>
  </form>;
}
