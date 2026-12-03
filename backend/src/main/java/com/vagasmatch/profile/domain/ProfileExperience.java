package com.vagasmatch.profile.domain;

import java.util.UUID;
import jakarta.persistence.*;

@Entity
@Table(name = "profile_experiences", schema = "app")
public class ProfileExperience {
    @Id private UUID id;
    @Column(name = "profile_id", nullable = false) private UUID profileId;
    @Column(nullable = false, length = 180) private String role;
    @Column(length = 180) private String company;
    @Column(length = 120) private String period;
    @Column(columnDefinition = "TEXT") private String description;
    protected ProfileExperience() {}
    public ProfileExperience(UUID profileId, String role, String company, String period, String description) { this.profileId = profileId; this.role = role; this.company = company; this.period = period; this.description = description; }
    @PrePersist void assignId() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public String getRole() { return role; }
    public String getCompany() { return company; }
    public String getPeriod() { return period; }
    public String getDescription() { return description; }
}
