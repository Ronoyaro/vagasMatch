package com.vagasmatch.profile.domain;

import java.util.UUID;
import jakarta.persistence.*;

@Entity
@Table(name = "profile_education", schema = "app")
public class ProfileEducation {
    @Id private UUID id;
    @Column(name = "profile_id", nullable = false) private UUID profileId;
    @Column(nullable = false, length = 180) private String course;
    @Column(length = 180) private String institution;
    @Column(length = 120) private String period;
    @Column(columnDefinition = "TEXT") private String details;
    protected ProfileEducation() {}
    public ProfileEducation(UUID profileId, String course, String institution, String period, String details) { this.profileId = profileId; this.course = course; this.institution = institution; this.period = period; this.details = details; }
    @PrePersist void assignId() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public String getCourse() { return course; }
    public String getInstitution() { return institution; }
    public String getPeriod() { return period; }
    public String getDetails() { return details; }
}
