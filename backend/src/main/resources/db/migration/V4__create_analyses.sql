CREATE TABLE app.analyses (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES app.users(id),
    job_id UUID NOT NULL REFERENCES app.jobs(id),
    profile_snapshot TEXT NOT NULL,
    method_version VARCHAR(40) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE app.analysis_requirements (
    id UUID PRIMARY KEY,
    analysis_id UUID NOT NULL REFERENCES app.analyses(id),
    description TEXT NOT NULL,
    evidence_status VARCHAR(40) NOT NULL,
    evidence TEXT
);

CREATE TABLE app.recommendations (
    id UUID PRIMARY KEY,
    analysis_id UUID NOT NULL REFERENCES app.analyses(id),
    title VARCHAR(180) NOT NULL,
    description TEXT NOT NULL
);

CREATE INDEX idx_analyses_user_id ON app.analyses(user_id);
CREATE INDEX idx_analysis_requirements_analysis_id ON app.analysis_requirements(analysis_id);
CREATE INDEX idx_recommendations_analysis_id ON app.recommendations(analysis_id);
