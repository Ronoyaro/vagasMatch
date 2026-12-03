package com.vagasmatch.job.domain;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "jobs", schema = "app")
public class Job {
    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(nullable = false, length = 180)
    private String title;

    @Column(length = 180)
    private String company;

    @Column(length = 180)
    private String location;

    @Column(name = "source_url", length = 1000)
    private String sourceUrl;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected Job() {}

    public Job(UUID userId, String title, String company, String location, String sourceUrl, String description) {
        this.userId = userId;
        this.title = title;
        this.company = company;
        this.location = location;
        this.sourceUrl = sourceUrl;
        this.description = description;
    }

    @PrePersist
    void assignIdentity() {
        if (id == null) id = UUID.randomUUID();
        if (createdAt == null) createdAt = Instant.now();
    }

    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public String getTitle() { return title; }
    public String getCompany() { return company; }
    public String getLocation() { return location; }
    public String getSourceUrl() { return sourceUrl; }
    public String getDescription() { return description; }
    public Instant getCreatedAt() { return createdAt; }

    public void update(String title, String company, String location, String sourceUrl, String description) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.sourceUrl = sourceUrl;
        this.description = description;
    }
}
