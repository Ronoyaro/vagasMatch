package com.vagasmatch.profile.domain;

import java.util.UUID;
import jakarta.persistence.*;

@Entity
@Table(name = "profile_skills", schema = "app")
public class ProfileSkill {
    @Id private UUID id;
    @Column(name = "profile_id", nullable = false) private UUID profileId;
    @Column(nullable = false, length = 160) private String name;
    protected ProfileSkill() {}
    public ProfileSkill(UUID profileId, String name) { this.profileId = profileId; this.name = name; }
    @PrePersist void assignId() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public String getName() { return name; }
}
