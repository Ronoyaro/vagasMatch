"use client";

import { FormEvent, useEffect, useState } from "react";
import { createJob, listJobs, updateJob, type Job } from "../lib/api";

const blank = { title: "", company: "", location: "", sourceUrl: "", description: "" };

export function JobForm() {
  const [form, setForm] = useState(blank); const [jobs, setJobs] = useState<Job[]>([]); const [editingId, setEditingId] = useState<string | null>(null);
  const [loading, setLoading] = useState(true); const [saving, setSaving] = useState(false); const [message, setMessage] = useState(""); const [error, setError] = useState("");
  useEffect(() => { listJobs().then(setJobs).catch(() => setError("Faça login para cadastrar uma vaga.")).finally(() => setLoading(false)); }, []);
  const update = (field: keyof typeof form, value: string) => setForm((current) => ({ ...current, [field]: value }));
  function edit(job: Job) { setEditingId(job.id); setForm({ title: job.title, company: job.company ?? "", location: job.location ?? "", sourceUrl: job.sourceUrl ?? "", description: job.description }); setMessage(""); setError(""); }
  function cancelEdit() { setEditingId(null); setForm(blank); setMessage(""); setError(""); }
  async function submit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault(); setSaving(true); setMessage(""); setError("");
    try { const job = editingId ? await updateJob(editingId, form) : await createJob(form); setJobs((current) => editingId ? current.map((item) => item.id === job.id ? job : item) : [job, ...current]); window.dispatchEvent(new CustomEvent("jobs-updated")); const wasEditing = Boolean(editingId); cancelEdit(); setMessage(wasEditing ? "Vaga atualizada com sucesso." : "Vaga salva e pronta para análise."); }
    catch (submissionError) { setError(submissionError instanceof Error ? submissionError.message : "Não foi possível salvar a vaga."); }
    finally { setSaving(false); }
  }
  if (loading) return <p className="profile-state">Carregando suas vagas…</p>;
  return <section className="job-section"><div className="profile-form-heading"><div><p className="eyebrow">Sua vaga-alvo</p><h2>{editingId ? "Editar vaga cadastrada." : "Traga uma oportunidade para perto."}</h2></div><p>Separe os dados principais e mantenha a descrição completa para a análise.</p></div><form className="job-form" onSubmit={submit}><div className="job-grid"><label htmlFor="job-title">Título da vaga<input id="job-title" required maxLength={180} placeholder="Ex.: Desenvolvedor Java Pleno" value={form.title} onChange={(event) => update("title", event.target.value)} /></label><label htmlFor="job-company">Empresa<input id="job-company" maxLength={180} placeholder="Ex.: Empresa atual" value={form.company} onChange={(event) => update("company", event.target.value)} /></label><label htmlFor="job-location">Localização<input id="job-location" maxLength={180} placeholder="Ex.: São Paulo ou remoto" value={form.location} onChange={(event) => update("location", event.target.value)} /></label><label htmlFor="job-url">Link da vaga <span className="optional-label">opcional</span><input id="job-url" type="url" maxLength={1000} placeholder="https://..." value={form.sourceUrl} onChange={(event) => update("sourceUrl", event.target.value)} /></label></div><label htmlFor="job-description">Descrição da vaga<textarea id="job-description" required minLength={40} maxLength={20000} rows={8} placeholder="Cole aqui os requisitos, responsabilidades e qualificações da oportunidade." value={form.description} onChange={(event) => update("description", event.target.value)} /></label>{error && <p className="form-error" role="alert">{error}</p>}{message && <p className="form-success" role="status">{message}</p>}<div className="form-actions"><button className="button button-primary" type="submit" disabled={saving}>{saving ? "Salvando…" : editingId ? "Atualizar vaga" : "Salvar vaga"}</button>{editingId && <button className="button button-secondary" type="button" onClick={cancelEdit}>Cancelar edição</button>}</div></form>{jobs.length > 0 && <div className="job-list"><p className="list-label">Vagas cadastradas</p>{jobs.map((job) => <article className="job-card" key={job.id}><div><h3>{job.title}</h3>{job.company && <span className="job-meta">{job.company}{job.location ? ` · ${job.location}` : ""}</span>}<p>{job.description}</p><span>{new Date(job.createdAt).toLocaleDateString("pt-BR")}</span></div><button type="button" className="job-edit-button" onClick={() => edit(job)}>Editar</button></article>)}</div>}</section>;
}
