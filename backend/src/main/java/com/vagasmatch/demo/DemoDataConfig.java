package com.vagasmatch.demo;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.vagasmatch.analysis.domain.Analysis;
import com.vagasmatch.analysis.domain.AnalysisRepository;
import com.vagasmatch.analysis.domain.AnalysisRequirement;
import com.vagasmatch.analysis.domain.AnalysisRequirementRepository;
import com.vagasmatch.analysis.domain.EvidenceStatus;
import com.vagasmatch.analysis.domain.Recommendation;
import com.vagasmatch.analysis.domain.RecommendationRepository;
import com.vagasmatch.auth.domain.User;
import com.vagasmatch.auth.domain.UserRepository;
import com.vagasmatch.job.domain.Job;
import com.vagasmatch.job.domain.JobRepository;
import com.vagasmatch.profile.domain.ProfileEducation;
import com.vagasmatch.profile.domain.ProfileEducationRepository;
import com.vagasmatch.profile.domain.ProfileExperience;
import com.vagasmatch.profile.domain.ProfileExperienceRepository;
import com.vagasmatch.profile.domain.ProfileSkill;
import com.vagasmatch.profile.domain.ProfileSkillRepository;
import com.vagasmatch.profile.domain.ProfessionalProfile;
import com.vagasmatch.profile.domain.ProfessionalProfileRepository;

@Configuration
public class DemoDataConfig {
    private static final String EMAIL = "demo@vagasmatch.local";

    @Bean
    CommandLineRunner demoData(UserRepository users, PasswordEncoder encoder, ProfessionalProfileRepository profiles,
                                ProfileSkillRepository skills, ProfileExperienceRepository experiences, ProfileEducationRepository education,
                                JobRepository jobs, AnalysisRepository analyses, AnalysisRequirementRepository requirements,
                                RecommendationRepository recommendations, @Value("${app.demo-data.enabled:true}") boolean enabled) {
        return args -> {
            if (!enabled || users.existsByEmailIgnoreCase(EMAIL)) return;
            User user = users.save(new User(EMAIL, encoder.encode("Demo1234!")));
            ProfessionalProfile profile = profiles.save(new ProfessionalProfile(user.getId(), "Marina Alves", "Desenvolvedora Backend Java", "Desenvolvedora com experiência em APIs e produtos digitais. Busco comunicar melhor meu impacto técnico e colaborar com times de produto.", null, null, null));
            skills.save(new ProfileSkill(profile.getId(), "Java"));
            skills.save(new ProfileSkill(profile.getId(), "Spring Boot"));
            skills.save(new ProfileSkill(profile.getId(), "APIs REST"));
            skills.save(new ProfileSkill(profile.getId(), "PostgreSQL"));
            skills.save(new ProfileSkill(profile.getId(), "Comunicação com produto"));
            experiences.save(new ProfileExperience(profile.getId(), "Desenvolvedora Backend", "Nuvem Labs", "2022 — atual", "Desenvolvimento de APIs REST com Java e Spring Boot, integração com PostgreSQL e apoio à definição de entregas com produto."));
            experiences.save(new ProfileExperience(profile.getId(), "Desenvolvedora Júnior", "Ateliê Digital", "2020 — 2022", "Manutenção de sistemas internos, correção de incidentes e criação de testes automatizados."));
            education.save(new ProfileEducation(profile.getId(), "Análise e Desenvolvimento de Sistemas", "Instituto Federal", "2018 — 2021", "Projeto final sobre acessibilidade em aplicações web."));

            Job apiJob = jobs.save(new Job(user.getId(), "Desenvolvedora Java Pleno", "Horizonte Tech", "Remoto", "https://example.com/vaga-java", "Buscamos uma pessoa desenvolvedora com experiência em Java, Spring Boot, APIs REST, PostgreSQL, testes automatizados e colaboração com produto."));
            Job productJob = jobs.save(new Job(user.getId(), "Backend Engineer", "Cacto Sistemas", "São Paulo / híbrido", "https://example.com/vaga-backend", "A pessoa ideal trabalha com Java, arquitetura de serviços, observabilidade, comunicação entre áreas e evolução contínua de produtos digitais."));
            createAnalysis(user.getId(), apiJob, "Java Spring Boot APIs REST PostgreSQL produto", analyses, requirements, recommendations,
                    new String[]{"Experiência com Java e Spring Boot", "Conhecimento de APIs REST e PostgreSQL", "Testes automatizados"},
                    new EvidenceStatus[]{EvidenceStatus.FOUND, EvidenceStatus.FOUND, EvidenceStatus.PARTIAL});
            createAnalysis(user.getId(), productJob, "Java arquitetura serviços observabilidade comunicação produto", analyses, requirements, recommendations,
                    new String[]{"Experiência com Java e arquitetura de serviços", "Comunicação com produto", "Observabilidade"},
                    new EvidenceStatus[]{EvidenceStatus.PARTIAL, EvidenceStatus.FOUND, EvidenceStatus.NOT_FOUND_IN_PROFILE});
        };
    }

    private void createAnalysis(UUID userId, Job job, String snapshot, AnalysisRepository analyses,
                                AnalysisRequirementRepository requirements, RecommendationRepository recommendations,
                                String[] descriptions, EvidenceStatus[] statuses) {
        Analysis analysis = analyses.save(new Analysis(userId, job.getId(), snapshot, "profile-keyword-v1"));
        for (int index = 0; index < descriptions.length; index++) {
            EvidenceStatus status = statuses[index];
            String evidence = status == EvidenceStatus.NOT_FOUND_IN_PROFILE ? null : "Evidência encontrada no perfil demonstrativo.";
            requirements.save(new AnalysisRequirement(analysis.getId(), descriptions[index], status, evidence));
            if (status != EvidenceStatus.FOUND) recommendations.save(new Recommendation(analysis.getId(), "Mostre o impacto desta experiência", "Troque a descrição genérica por uma realização: informe o que você fez, em qual contexto e qual resultado entregou."));
        }
    }
}
