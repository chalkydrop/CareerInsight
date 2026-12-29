package com.careerinsight.api.student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record StudentProfileRequest(
        @NotBlank @Size(max = 100) String fullName,
        @NotBlank @Email @Size(max = 150) String email,
        @Size(max = 120) String degree,
        @Min(2020) @Max(2100) Integer graduationYear,
        @Size(max = 120) String careerGoal,
        @Size(max = 2000) String interests,
        @Size(max = 4000) String currentSkills
) {
}