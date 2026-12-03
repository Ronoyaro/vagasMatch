package com.vagasmatch.analysis.domain;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "analyses", schema = "app")
public class Analysis {
    @Id private UUID id;
    @Column(name = "user_id", nullable = false) private UUID userId;
    @Column(name = "job_id", nullable = false) private UUID jobId;
    @Column(name = "profile_snapshot", nullable = false, columnDefinition = "TEXT") private String profileSnapshot;
    @Column(name = "method_version", nullable = false, length = 40) private String methodVersion;
    @Column(name = "created_at", nullable = false) private Instant createdAt;

    protected Analysis() {}
    public Analysis(UUID userId, UUID jobId, String profileSnapshot, String methodVersion) {
        this.userId = userId; this.jobId = jobId; this.profileSnapshot = profileSnapshot; this.methodVersion = methodVersion;
    }
    @PrePersist void assignIdentity() { if (id == null) id = UUID.randomUUID(); if (createdAt == null) createdAt = Instant.now(); }
    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public UUID getJobId() { return jobId; }
    public String getProfileSnapshot() { return profileSnapshot; }
    public String getMethodVersion() { return methodVersion; }
    public Instant getCreatedAt() { return createdAt; }
}
