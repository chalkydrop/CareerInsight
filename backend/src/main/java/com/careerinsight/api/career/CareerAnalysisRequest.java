package com.careerinsight.api.career;

import jakarta.validation.constraints.Size;

public record CareerAnalysisRequest(
        @Size(max = 2000) String interests,
        @Size(max = 4000) String currentSkills,
        @Size(max = 120) String targetRole
) {
}
