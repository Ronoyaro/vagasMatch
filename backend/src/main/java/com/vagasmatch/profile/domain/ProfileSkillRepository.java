package com.vagasmatch.profile.domain;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfileSkillRepository extends JpaRepository<ProfileSkill, UUID> { List<ProfileSkill> findAllByProfileId(UUID profileId); void deleteAllByProfileId(UUID profileId); }
