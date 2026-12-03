package com.vagasmatch.analysis.domain;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalysisRequirementRepository extends JpaRepository<AnalysisRequirement, UUID> {
    List<AnalysisRequirement> findAllByAnalysisId(UUID analysisId);
}
