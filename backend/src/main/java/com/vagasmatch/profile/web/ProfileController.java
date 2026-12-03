package com.vagasmatch.profile.web;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vagasmatch.auth.domain.User;
import com.vagasmatch.auth.domain.UserRepository;
import com.vagasmatch.profile.domain.ProfileEducation;
import com.vagasmatch.profile.domain.ProfileEducationRepository;
import com.vagasmatch.profile.domain.ProfileExperience;
import com.vagasmatch.profile.domain.ProfileExperienceRepository;
import com.vagasmatch.profile.domain.ProfileSkill;
import com.vagasmatch.profile.domain.ProfileSkillRepository;
import com.vagasmatch.profile.domain.ProfessionalProfile;
import com.vagasmatch.profile.domain.ProfessionalProfileRepository;

@RestController
@RequestMapping("/api/v1/profile")
public class ProfileController {
    private final UserRepository users;
    private final ProfessionalProfileRepository profiles;
    private final ProfileSkillRepository skills;
    private final ProfileExperienceRepository experiences;
    private final ProfileEducationRepository education;

    public ProfileController(UserRepository users, ProfessionalProfileRepository profiles,
                             ProfileSkillRepository skills, ProfileExperienceRepository experiences,
                             ProfileEducationRepository education) {
        this.users = users;
        this.profiles = profiles;
        this.skills = skills;
        this.experiences = experiences;
        this.education = education;
    }

    @GetMapping
    public ResponseEntity<ProfileResponse> get(Authentication authentication) {
        User user = currentUser(authentication);
        return profiles.findByUserId(user.getId()).map(profile -> ResponseEntity.ok(responseFor(profile)))
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PutMapping
    @Transactional
    public ProfileResponse save(Authentication authentication, @Valid @RequestBody ProfileRequest request) {
        User user = currentUser(authentication);
        ProfessionalProfile profile = profiles.findByUserId(user.getId()).map(existing -> {
            existing.update(request.fullName().trim(), clean(request.headline()), clean(request.summary()), null, null, null);
            return existing;
        }).orElseGet(() -> new ProfessionalProfile(user.getId(), request.fullName().trim(), clean(request.headline()), clean(request.summary()), null, null, null));
        profile = profiles.save(profile);
        final UUID profileId = profile.getId();

        skills.deleteAllByProfileId(profile.getId());
        experiences.deleteAllByProfileId(profile.getId());
        education.deleteAllByProfileId(profile.getId());
        request.skills().stream().filter(value -> value != null && !value.isBlank()).map(value -> new ProfileSkill(profileId, value.trim())).forEach(skills::save);
        request.experiences().stream().filter(item -> item != null && item.role() != null && !item.role().isBlank())
                .map(item -> new ProfileExperience(profileId, item.role().trim(), clean(item.company()), clean(item.period()), clean(item.description()))).forEach(experiences::save);
        request.education().stream().filter(item -> item != null && item.course() != null && !item.course().isBlank())
                .map(item -> new ProfileEducation(profileId, item.course().trim(), clean(item.institution()), clean(item.period()), clean(item.details()))).forEach(education::save);
        return responseFor(profile);
    }

    private ProfileResponse responseFor(ProfessionalProfile profile) {
        return ProfileResponse.from(profile, skills.findAllByProfileId(profile.getId()), experiences.findAllByProfileId(profile.getId()), education.findAllByProfileId(profile.getId()));
    }

    private User currentUser(Authentication authentication) {
        return users.findByEmailIgnoreCase(authentication.getName()).orElseThrow(() -> new IllegalStateException("Usuário autenticado não encontrado."));
    }

    private static String clean(String value) { return value == null || value.isBlank() ? null : value.trim(); }

    public record ProfileRequest(@NotBlank @Size(max = 160) String fullName, @Size(max = 180) String headline,
                                 @Size(max = 4000) String summary, List<@NotBlank @Size(max = 160) String> skills,
                                 List<@Valid ExperienceRequest> experiences, List<@Valid EducationRequest> education) {
        public ProfileRequest { skills = skills == null ? List.of() : skills; experiences = experiences == null ? List.of() : experiences; education = education == null ? List.of() : education; }
    }

    public record ExperienceRequest(@NotBlank @Size(max = 180) String role, @Size(max = 180) String company, @Size(max = 120) String period, @Size(max = 4000) String description) {}
    public record EducationRequest(@NotBlank @Size(max = 180) String course, @Size(max = 180) String institution, @Size(max = 120) String period, @Size(max = 4000) String details) {}

    public record ProfileResponse(UUID id, String fullName, String headline, String summary, List<String> skills,
                                  List<ExperienceResponse> experiences, List<EducationResponse> education, Instant updatedAt) {
        static ProfileResponse from(ProfessionalProfile profile, List<ProfileSkill> skills, List<ProfileExperience> experiences, List<ProfileEducation> education) {
            return new ProfileResponse(profile.getId(), profile.getFullName(), profile.getHeadline(), profile.getSummary(), skills.stream().map(ProfileSkill::getName).toList(), experiences.stream().map(item -> new ExperienceResponse(item.getRole(), item.getCompany(), item.getPeriod(), item.getDescription())).toList(), education.stream().map(item -> new EducationResponse(item.getCourse(), item.getInstitution(), item.getPeriod(), item.getDetails())).toList(), profile.getUpdatedAt());
        }
    }

    public record ExperienceResponse(String role, String company, String period, String description) {}
    public record EducationResponse(String course, String institution, String period, String details) {}
}
