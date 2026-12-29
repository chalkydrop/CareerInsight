package com.careerinsight.api.resume;

import java.util.List;

public record ResumeAnalysisResponse(
        String fileName,
        String targetRole,
        String method,
        int matchScore,
        List<String> extractedSkills,
        List<String> matchedSkills,
        List<String> missingSkills,
        String disclaimer
) {}
