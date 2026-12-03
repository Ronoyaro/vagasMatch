package com.vagasmatch.profile.domain;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfileEducationRepository extends JpaRepository<ProfileEducation, UUID> { List<ProfileEducation> findAllByProfileId(UUID profileId); void deleteAllByProfileId(UUID profileId); }
