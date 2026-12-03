package com.vagasmatch.analysis.domain;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "recommendations", schema = "app")
public class Recommendation {
    @Id private UUID id;
    @Column(name = "analysis_id", nullable = false) private UUID analysisId;
    @Column(nullable = false, length = 180) private String title;
    @Column(nullable = false, columnDefinition = "TEXT") private String description;

    protected Recommendation() {}
    public Recommendation(UUID analysisId, String title, String description) { this.analysisId = analysisId; this.title = title; this.description = description; }
    @PrePersist void assignIdentity() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public UUID getAnalysisId() { return analysisId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
}
