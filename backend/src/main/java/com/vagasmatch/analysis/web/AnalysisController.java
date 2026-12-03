package com.vagasmatch.analysis.web;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.vagasmatch.auth.domain.UserRepository;
import com.vagasmatch.analysis.application.AnalysisService;
import com.vagasmatch.analysis.domain.Analysis;
import com.vagasmatch.analysis.domain.AnalysisRepository;
import com.vagasmatch.analysis.domain.AnalysisRequirement;
import com.vagasmatch.analysis.domain.AnalysisRequirementRepository;
import com.vagasmatch.analysis.domain.EvidenceStatus;
import com.vagasmatch.analysis.domain.Recommendation;
import com.vagasmatch.analysis.domain.RecommendationRepository;

@RestController
@RequestMapping("/api/v1/analyses")
public class AnalysisController {
    private final UserRepository users;
    private final AnalysisRepository analyses;
    private final AnalysisRequirementRepository requirements;
    private final RecommendationRepository recommendations;
    private final AnalysisService service;

    public AnalysisController(UserRepository users, AnalysisRepository analyses, AnalysisRequirementRepository requirements, RecommendationRepository recommendations, AnalysisService service) { this.users = users; this.analyses = analyses; this.requirements = requirements; this.recommendations = recommendations; this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AnalysisResponse create(Authentication authentication, @Valid @RequestBody AnalysisRequest request) {
        UUID userId = currentUserId(authentication);
        return response(service.execute(userId, request.jobId()));
    }

    @GetMapping
    public List<AnalysisResponse> list(Authentication authentication) {
        UUID userId = currentUserId(authentication);
        return analyses.findAllByUserIdOrderByCreatedAtDesc(userId).stream().map(this::responseFor).toList();
    }

    @GetMapping("/{analysisId}")
    public AnalysisResponse get(Authentication authentication, @PathVariable UUID analysisId) {
        UUID userId = currentUserId(authentication);
        Analysis analysis = analyses.findByIdAndUserId(analysisId, userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return responseFor(analysis);
    }

    private AnalysisResponse responseFor(Analysis analysis) { return response(new AnalysisService.AnalysisResult(analysis, requirements.findAllByAnalysisId(analysis.getId()), recommendations.findAllByAnalysisId(analysis.getId()))); }
    private UUID currentUserId(Authentication authentication) { return users.findByEmailIgnoreCase(authentication.getName()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED)).getId(); }
    private AnalysisResponse response(AnalysisService.AnalysisResult result) { return AnalysisResponse.from(result.analysis(), result.requirements(), result.recommendations()); }

    public record AnalysisRequest(@NotNull UUID jobId) {}
    public record AnalysisResponse(UUID id, UUID jobId, String status, String methodVersion, Instant createdAt, List<RequirementResponse> requirements, List<RecommendationResponse> recommendations) {
        static AnalysisResponse from(Analysis analysis, List<AnalysisRequirement> requirements, List<Recommendation> recommendations) { return new AnalysisResponse(analysis.getId(), analysis.getJobId(), "COMPLETED", analysis.getMethodVersion(), analysis.getCreatedAt(), requirements.stream().map(RequirementResponse::from).toList(), recommendations.stream().map(RecommendationResponse::from).toList()); }
    }
    public record RequirementResponse(UUID id, String description, EvidenceStatus evidenceStatus, String evidence) { static RequirementResponse from(AnalysisRequirement r) { return new RequirementResponse(r.getId(), r.getDescription(), r.getEvidenceStatus(), r.getEvidence()); } }
    public record RecommendationResponse(UUID id, String title, String description) { static RecommendationResponse from(Recommendation r) { return new RecommendationResponse(r.getId(), r.getTitle(), r.getDescription()); } }
}
