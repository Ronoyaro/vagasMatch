package com.vagasmatch.analysis.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalysisRepository extends JpaRepository<Analysis, UUID> {
    List<Analysis> findAllByUserIdOrderByCreatedAtDesc(UUID userId);
    Optional<Analysis> findByIdAndUserId(UUID id, UUID userId);
}
