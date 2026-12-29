package com.careerinsight.api.career;

import java.util.List;

public record CareerAnalysisResponse(
        String method,
        String disclaimer,
        List<CareerRecommendation> recommendations
) {
}
