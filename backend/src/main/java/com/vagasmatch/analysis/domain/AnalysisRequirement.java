package com.vagasmatch.analysis.domain;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "analysis_requirements", schema = "app")
public class AnalysisRequirement {
    @Id private UUID id;
    @Column(name = "analysis_id", nullable = false) private UUID analysisId;
    @Column(nullable = false, columnDefinition = "TEXT") private String description;
    @Enumerated(EnumType.STRING) @Column(name = "evidence_status", nullable = false, length = 40) private EvidenceStatus evidenceStatus;
    @Column(columnDefinition = "TEXT") private String evidence;

    protected AnalysisRequirement() {}
    public AnalysisRequirement(UUID analysisId, String description, EvidenceStatus evidenceStatus, String evidence) {
        this.analysisId = analysisId; this.description = description; this.evidenceStatus = evidenceStatus; this.evidence = evidence;
    }
    @PrePersist void assignIdentity() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public UUID getAnalysisId() { return analysisId; }
    public String getDescription() { return description; }
    public EvidenceStatus getEvidenceStatus() { return evidenceStatus; }
    public String getEvidence() { return evidence; }
}
