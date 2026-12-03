package com.vagasmatch.profile.domain;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "professional_profiles", schema = "app")
public class ProfessionalProfile {
    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false, unique = true)
    private UUID userId;

    @Column(name = "full_name", nullable = false, length = 160)
    private String fullName;

    @Column(length = 180)
    private String headline;

    @Column(columnDefinition = "TEXT")
    private String summary;

    @Column(columnDefinition = "TEXT")
    private String skills;

    @Column(columnDefinition = "TEXT")
    private String experiences;

    @Column(columnDefinition = "TEXT")
    private String education;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected ProfessionalProfile() {}

    public ProfessionalProfile(UUID userId, String fullName, String headline, String summary,
                               String skills, String experiences, String education) {
        this.userId = userId;
        this.fullName = fullName;
        this.headline = headline;
        this.summary = summary;
        this.skills = skills;
        this.experiences = experiences;
        this.education = education;
    }

    @PrePersist
    @PreUpdate
    void touch() {
        if (id == null) id = UUID.randomUUID();
        updatedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getHeadline() { return headline; }
    public String getSummary() { return summary; }
    public String getSkills() { return skills; }
    public String getExperiences() { return experiences; }
    public String getEducation() { return education; }
    public Instant getUpdatedAt() { return updatedAt; }

    public void update(String fullName, String headline, String summary, String skills,
                       String experiences, String education) {
        this.fullName = fullName;
        this.headline = headline;
        this.summary = summary;
        this.skills = skills;
        this.experiences = experiences;
        this.education = education;
    }
}
