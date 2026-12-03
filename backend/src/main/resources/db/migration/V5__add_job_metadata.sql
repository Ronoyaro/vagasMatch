ALTER TABLE app.jobs ADD COLUMN title VARCHAR(180);
ALTER TABLE app.jobs ADD COLUMN company VARCHAR(180);
ALTER TABLE app.jobs ADD COLUMN location VARCHAR(180);
ALTER TABLE app.jobs ADD COLUMN source_url VARCHAR(1000);

UPDATE app.jobs SET title = 'Vaga sem título' WHERE title IS NULL;
ALTER TABLE app.jobs ALTER COLUMN title SET NOT NULL;
