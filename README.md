# VagasMatch

MVP de desenvolvimento profissional que compara um perfil com vagas reais e apresenta evidências, lacunas e recomendações de melhoria.

## Executar localmente

1. Suba o PostgreSQL: `docker compose up -d postgres`
2. Inicie o backend: `cd backend && mvn spring-boot:run`
3. Inicie o frontend: `cd frontend && npm install && npm run dev`
4. Acesse `http://localhost:3000`.

## Usuário demonstrativo

O backend cria automaticamente um perfil demonstrativo na primeira execução:

- E-mail: `demo@vagasmatch.local`
- Senha: `Demo1234!`
- Histórico: duas vagas analisadas
- Perfil: competências, experiências e formação preenchidas

O histórico está em `/dashboard/historico` e inclui uma demonstração visual de evolução entre um currículo genérico e uma versão mais clara, baseada em evidências do perfil.

Para desativar os dados demonstrativos, execute o backend com `DEMO_DATA_ENABLED=false`.
