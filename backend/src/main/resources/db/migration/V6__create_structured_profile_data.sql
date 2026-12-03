CREATE TABLE app.profile_skills (
    id UUID PRIMARY KEY,
    profile_id UUID NOT NULL REFERENCES app.professional_profiles(id) ON DELETE CASCADE,
    name VARCHAR(160) NOT NULL
);

CREATE TABLE app.profile_experiences (
    id UUID PRIMARY KEY,
    profile_id UUID NOT NULL REFERENCES app.professional_profiles(id) ON DELETE CASCADE,
    role VARCHAR(180) NOT NULL,
    company VARCHAR(180),
    period VARCHAR(120),
    description TEXT
);

CREATE TABLE app.profile_education (
    id UUID PRIMARY KEY,
    profile_id UUID NOT NULL REFERENCES app.professional_profiles(id) ON DELETE CASCADE,
    course VARCHAR(180) NOT NULL,
    institution VARCHAR(180),
    period VARCHAR(120),
    details TEXT
);
