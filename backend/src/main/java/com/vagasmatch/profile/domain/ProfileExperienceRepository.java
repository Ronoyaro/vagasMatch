package com.vagasmatch.profile.domain;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfileExperienceRepository extends JpaRepository<ProfileExperience, UUID> { List<ProfileExperience> findAllByProfileId(UUID profileId); void deleteAllByProfileId(UUID profileId); }
