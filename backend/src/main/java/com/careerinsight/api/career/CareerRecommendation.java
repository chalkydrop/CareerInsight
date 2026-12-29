package com.careerinsight.api.career;

import java.util.List;

public record CareerRecommendation(
        String careerKey,
        String role,
        String description,
        int matchScore,
        List<String> matchedInterests,
        List<String> matchedSkills,
        List<String> missingSkills,
        String nextStep
) {
}
