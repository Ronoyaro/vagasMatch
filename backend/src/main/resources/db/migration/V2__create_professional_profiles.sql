CREATE TABLE app.professional_profiles (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL UNIQUE REFERENCES app.users(id),
    full_name VARCHAR(160) NOT NULL,
    headline VARCHAR(180),
    summary TEXT,
    skills TEXT,
    experiences TEXT,
    education TEXT,
    updated_at TIMESTAMPTZ NOT NULL
);
