package com.vagasmatch.job.web;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.vagasmatch.auth.domain.User;
import com.vagasmatch.auth.domain.UserRepository;
import com.vagasmatch.job.domain.Job;
import com.vagasmatch.job.domain.JobRepository;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {
    private final UserRepository users;
    private final JobRepository jobs;

    public JobController(UserRepository users, JobRepository jobs) {
        this.users = users;
        this.jobs = jobs;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponse create(Authentication authentication, @Valid @RequestBody JobRequest request) {
        User user = currentUser(authentication);
        return JobResponse.from(jobs.save(new Job(user.getId(), request.title().trim(), clean(request.company()), clean(request.location()), clean(request.sourceUrl()), request.description().trim())));
    }

    @GetMapping
    public List<JobResponse> list(Authentication authentication) {
        User user = currentUser(authentication);
        return jobs.findAllByUserIdOrderByCreatedAtDesc(user.getId()).stream().map(JobResponse::from).toList();
    }

    @GetMapping("/{jobId}")
    public JobResponse get(Authentication authentication, @PathVariable UUID jobId) {
        User user = currentUser(authentication);
        return jobs.findByIdAndUserId(jobId, user.getId()).map(JobResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{jobId}")
    public JobResponse update(Authentication authentication, @PathVariable UUID jobId, @Valid @RequestBody JobRequest request) {
        User user = currentUser(authentication);
        Job job = jobs.findByIdAndUserId(jobId, user.getId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        job.update(request.title().trim(), clean(request.company()), clean(request.location()), clean(request.sourceUrl()), request.description().trim());
        return JobResponse.from(jobs.save(job));
    }

    private User currentUser(Authentication authentication) {
        return users.findByEmailIgnoreCase(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }

    private static String clean(String value) { return value == null || value.isBlank() ? null : value.trim(); }

    public record JobRequest(@NotBlank @Size(max = 180) String title, @Size(max = 180) String company, @Size(max = 180) String location, @Size(max = 1000) String sourceUrl, @NotBlank @Size(min = 40, max = 20000) String description) {}
    public record JobResponse(UUID id, String title, String company, String location, String sourceUrl, String description, Instant createdAt) {
        static JobResponse from(Job job) { return new JobResponse(job.getId(), job.getTitle(), job.getCompany(), job.getLocation(), job.getSourceUrl(), job.getDescription(), job.getCreatedAt()); }
    }
}
