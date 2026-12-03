package com.vagasmatch.job.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, UUID> {
    List<Job> findAllByUserIdOrderByCreatedAtDesc(UUID userId);
    Optional<Job> findByIdAndUserId(UUID id, UUID userId);
}
