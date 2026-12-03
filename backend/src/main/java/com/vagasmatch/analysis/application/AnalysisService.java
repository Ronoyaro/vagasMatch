package com.vagasmatch.analysis.application;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vagasmatch.analysis.domain.Analysis;
import com.vagasmatch.analysis.domain.AnalysisRepository;
import com.vagasmatch.analysis.domain.AnalysisRequirement;
import com.vagasmatch.analysis.domain.AnalysisRequirementRepository;
import com.vagasmatch.analysis.domain.EvidenceStatus;
import com.vagasmatch.analysis.domain.Recommendation;
import com.vagasmatch.analysis.domain.RecommendationRepository;
import com.vagasmatch.job.domain.Job;
import com.vagasmatch.job.domain.JobRepository;
import com.vagasmatch.profile.domain.ProfessionalProfile;
import com.vagasmatch.profile.domain.ProfessionalProfileRepository;
import com.vagasmatch.profile.domain.ProfileEducationRepository;
import com.vagasmatch.profile.domain.ProfileExperienceRepository;
import com.vagasmatch.profile.domain.ProfileSkillRepository;

@Service
public class AnalysisService {
    static final String METHOD_VERSION = "profile-keyword-v1";
    private static final Set<String> STOP_WORDS = Set.of("para", "com", "uma", "que", "dos", "das", "por", "sobre", "como", "ser", "ter", "sua", "seu", "não", "mais", "nos", "nas", "aos", "aquelas", "aqueles");

    private final JobRepository jobs;
    private final ProfessionalProfileRepository profiles;
    private final AnalysisRepository analyses;
    private final AnalysisRequirementRepository requirements;
    private final RecommendationRepository recommendations;
    private final ProfileSkillRepository skills;
    private final ProfileExperienceRepository experiences;
    private final ProfileEducationRepository education;

    public AnalysisService(JobRepository jobs, ProfessionalProfileRepository profiles, AnalysisRepository analyses, AnalysisRequirementRepository requirements, RecommendationRepository recommendations, ProfileSkillRepository skills, ProfileExperienceRepository experiences, ProfileEducationRepository education) {
        this.jobs = jobs; this.profiles = profiles; this.analyses = analyses; this.requirements = requirements; this.recommendations = recommendations; this.skills = skills; this.experiences = experiences; this.education = education;
    }

    @Transactional
    public AnalysisResult execute(UUID userId, UUID jobId) {
        Job job = jobs.findByIdAndUserId(jobId, userId).orElseThrow(() -> new IllegalArgumentException("Vaga não encontrada."));
        ProfessionalProfile profile = profiles.findByUserId(userId).orElseThrow(() -> new IllegalStateException("Preencha o perfil antes de analisar uma vaga."));
        String snapshot = profileSnapshot(profile);
        Analysis analysis = analyses.save(new Analysis(userId, jobId, snapshot, METHOD_VERSION));
        Set<String> profileTerms = terms(snapshot);
        for (String requirementText : extractRequirements(job.getDescription())) {
            Set<String> requirementTerms = terms(requirementText);
            Set<String> matched = requirementTerms.stream().filter(profileTerms::contains).collect(Collectors.toSet());
            EvidenceStatus status = matched.isEmpty() ? EvidenceStatus.NOT_FOUND_IN_PROFILE : matched.size() == requirementTerms.size() ? EvidenceStatus.FOUND : EvidenceStatus.PARTIAL;
            String evidence = matched.isEmpty() ? null : "Termos relacionados encontrados no perfil: " + String.join(", ", matched);
            requirements.save(new AnalysisRequirement(analysis.getId(), requirementText, status, evidence));
            if (status != EvidenceStatus.FOUND) recommendations.save(new Recommendation(analysis.getId(), "Torne esta evidência mais clara", "Se essa experiência faz parte da sua trajetória, inclua um exemplo concreto no perfil ou currículo. Não adicione uma competência que você não possui."));
        }
        return new AnalysisResult(analysis, requirements.findAllByAnalysisId(analysis.getId()), recommendations.findAllByAnalysisId(analysis.getId()));
    }

    private List<String> extractRequirements(String description) {
        List<String> lines = Arrays.stream(description.split("\\R|[.!?]"))
                .map(line -> line.replaceFirst("^\\s*[-*•]\\s*", "").trim())
                .filter(line -> line.length() >= 12).distinct().limit(20).toList();
        return lines.isEmpty() ? List.of(description.trim()) : lines;
    }

    private Set<String> terms(String text) {
        return Arrays.stream(Normalizer.normalize(text.toLowerCase(Locale.ROOT), Normalizer.Form.NFD).replaceAll("\\p{M}", "").split("[^a-z0-9+#.]+"))
                .filter(term -> term.length() >= 3 && !STOP_WORDS.contains(term)).collect(Collectors.toSet());
    }

    private static String nullToEmpty(String value) { return value == null ? "" : value; }
    private String profileSnapshot(ProfessionalProfile profile) {
        String skillText = skills.findAllByProfileId(profile.getId()).stream().map(item -> item.getName()).collect(Collectors.joining("\n"));
        String experienceText = experiences.findAllByProfileId(profile.getId()).stream().map(item -> String.join(" ", nullToEmpty(item.getRole()), nullToEmpty(item.getCompany()), nullToEmpty(item.getPeriod()), nullToEmpty(item.getDescription()))).collect(Collectors.joining("\n"));
        String educationText = education.findAllByProfileId(profile.getId()).stream().map(item -> String.join(" ", nullToEmpty(item.getCourse()), nullToEmpty(item.getInstitution()), nullToEmpty(item.getPeriod()), nullToEmpty(item.getDetails()))).collect(Collectors.joining("\n"));
        return String.join("\n", profile.getFullName(), nullToEmpty(profile.getHeadline()), nullToEmpty(profile.getSummary()), skillText, experienceText, educationText);
    }
    public record AnalysisResult(Analysis analysis, List<AnalysisRequirement> requirements, List<Recommendation> recommendations) {}
}
