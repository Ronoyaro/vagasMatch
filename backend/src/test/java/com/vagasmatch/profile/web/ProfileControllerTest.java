package com.vagasmatch.profile.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import com.vagasmatch.auth.domain.UserRepository;
import com.vagasmatch.profile.domain.ProfessionalProfileRepository;
import com.vagasmatch.profile.domain.ProfileSkillRepository;
import com.vagasmatch.profile.domain.ProfileExperienceRepository;
import com.vagasmatch.profile.domain.ProfileEducationRepository;
import com.vagasmatch.security.SecurityConfig;

@WebMvcTest(ProfileController.class)
@Import(SecurityConfig.class)
class ProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRepository users;

    @MockBean
    private ProfessionalProfileRepository profiles;

    @MockBean
    private ProfileSkillRepository skills;

    @MockBean
    private ProfileExperienceRepository experiences;

    @MockBean
    private ProfileEducationRepository education;

    @Test
    void requiresAuthentication() throws Exception {
        mockMvc.perform(get("/api/v1/profile").with(csrf()))
                .andExpect(status().isUnauthorized());
    }
}
