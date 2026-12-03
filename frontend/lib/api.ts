const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL ?? "http://localhost:8080";

type ApiError = { detail?: string; message?: string };

function connectionError(error: unknown) {
  return error instanceof TypeError && /fetch/i.test(error.message)
    ? new Error("Não foi possível conectar ao servidor. Verifique se o backend está rodando e tente novamente.")
    : error;
}

async function responseError(response: Response, fallback: string) {
  const error = (await response.json().catch(() => ({}))) as ApiError;
  if (response.status === 401) return "E-mail ou senha inválidos. Confira os dados e tente novamente.";
  if (response.status === 409) return "Este e-mail já está cadastrado. Tente entrar ou use outro e-mail.";
  if (response.status === 400) return "Confira os campos preenchidos e tente novamente.";
  if (error.detail ?? error.message) return error.detail ?? error.message;
  return fallback;
}

async function safeFetch(input: RequestInfo | URL, init?: RequestInit) {
  try { return await fetch(input, init); } catch (error) { throw connectionError(error); }
}

export type Profile = { id?: string; fullName: string; headline: string; summary: string; skills: string[]; experiences: Experience[]; education: Education[]; updatedAt?: string };
export type Experience = { role: string; company: string; period: string; description: string };
export type Education = { course: string; institution: string; period: string; details: string };
export type Job = { id: string; title: string; company?: string; location?: string; sourceUrl?: string; description: string; createdAt: string };
export type Analysis = { id: string; jobId: string; status: string; methodVersion: string; createdAt: string; requirements: { id: string; description: string; evidenceStatus: "FOUND" | "PARTIAL" | "NOT_FOUND_IN_PROFILE"; evidence?: string }[]; recommendations: { id: string; title: string; description: string }[] };
export type CurrentUser = { id: string; email: string; createdAt: string };

async function requestCsrfToken() {
  const response = await safeFetch(`${API_BASE_URL}/api/v1/auth/csrf`, { credentials: "include" });
  if (!response.ok) throw new Error(await responseError(response, "Não foi possível preparar a sessão segura."));
  const data: { token: string } = await response.json();
  return data.token;
}

export async function authenticate(path: "login" | "register", email: string, password: string) {
  const csrfToken = await requestCsrfToken();
  const response = await safeFetch(`${API_BASE_URL}/api/v1/auth/${path}`, { method: "POST", credentials: "include", headers: { "Content-Type": "application/json", "X-XSRF-TOKEN": csrfToken }, body: JSON.stringify({ email, password }) });
  if (!response.ok) throw new Error(await responseError(response, path === "login" ? "Não foi possível entrar agora." : "Não foi possível criar a conta agora."));
  return response.json();
}

export async function getCurrentUser(): Promise<CurrentUser> {
  const response = await safeFetch(`${API_BASE_URL}/api/v1/auth/me`, { credentials: "include" });
  if (!response.ok) throw new Error(response.status === 401 ? "Sua sessão expirou. Entre novamente para continuar." : "Não foi possível verificar sua sessão.");
  return response.json();
}

export async function logout() {
  const csrfToken = await requestCsrfToken();
  const response = await safeFetch(`${API_BASE_URL}/api/v1/auth/logout`, { method: "POST", credentials: "include", headers: { "X-XSRF-TOKEN": csrfToken } });
  if (!response.ok) throw new Error(await responseError(response, "Não foi possível encerrar a sessão."));
}

async function profileRequest(method: "GET" | "PUT", body?: Profile): Promise<Profile | null> {
  const csrfToken = method === "PUT" ? await requestCsrfToken() : undefined;
  const response = await safeFetch(`${API_BASE_URL}/api/v1/profile`, { method, credentials: "include", headers: { ...(body ? { "Content-Type": "application/json" } : {}), ...(csrfToken ? { "X-XSRF-TOKEN": csrfToken } : {}) }, ...(body ? { body: JSON.stringify(body) } : {}) });
  if (response.status === 204) return null;
  if (!response.ok) throw new Error(await responseError(response, "Não foi possível carregar o perfil."));
  return response.json() as Promise<Profile>;
}

export function loadProfile() { return profileRequest("GET"); }
export async function saveProfile(profile: Profile): Promise<Profile> { const saved = await profileRequest("PUT", profile); if (!saved) throw new Error("O perfil não retornou dados após ser salvo."); return saved; }

export async function listJobs(): Promise<Job[]> { const response = await safeFetch(`${API_BASE_URL}/api/v1/jobs`, { credentials: "include" }); if (!response.ok) throw new Error(await responseError(response, "Não foi possível carregar as vagas.")); return response.json(); }

export async function createJob(job: Omit<Job, "id" | "createdAt">): Promise<Job> { const csrfToken = await requestCsrfToken(); const response = await safeFetch(`${API_BASE_URL}/api/v1/jobs`, { method: "POST", credentials: "include", headers: { "Content-Type": "application/json", "X-XSRF-TOKEN": csrfToken }, body: JSON.stringify(job) }); if (!response.ok) throw new Error(await responseError(response, "Não foi possível salvar a vaga.")); return response.json(); }

export async function updateJob(id: string, job: Omit<Job, "id" | "createdAt">): Promise<Job> { const csrfToken = await requestCsrfToken(); const response = await safeFetch(`${API_BASE_URL}/api/v1/jobs/${id}`, { method: "PUT", credentials: "include", headers: { "Content-Type": "application/json", "X-XSRF-TOKEN": csrfToken }, body: JSON.stringify(job) }); if (!response.ok) throw new Error(await responseError(response, "Não foi possível atualizar a vaga.")); return response.json(); }

export async function createAnalysis(jobId: string): Promise<Analysis> { const csrfToken = await requestCsrfToken(); const response = await safeFetch(`${API_BASE_URL}/api/v1/analyses`, { method: "POST", credentials: "include", headers: { "Content-Type": "application/json", "X-XSRF-TOKEN": csrfToken }, body: JSON.stringify({ jobId }) }); if (!response.ok) throw new Error(await responseError(response, "Não foi possível analisar a vaga.")); return response.json(); }
