package com.careerinsight.api.career;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CareerRecommendationService {

    private record CareerProfile(
            String key,
            String role,
            String description,
            Set<String> interests,
            Set<String> skills,
            String nextStep
    ) {}

    private static final List<CareerProfile> CAREERS = List.of(
            new CareerProfile("java-full-stack", "Java Full Stack Developer",
                    "Build end-to-end web applications using Java-based backends and modern frontend tools.",
                    Set.of("backend", "web development", "problem solving", "databases", "frontend"),
                    Set.of("java", "spring boot", "sql", "mysql", "rest api", "html", "css", "javascript", "react"),
                    "Build a Spring Boot REST API and connect it to a React interface."),
            new CareerProfile("frontend-developer", "Frontend Developer",
                    "Create accessible, responsive user interfaces for web applications.",
                    Set.of("frontend", "web development", "design", "user experience", "javascript"),
                    Set.of("html", "css", "javascript", "react", "typescript", "responsive design", "accessibility"),
                    "Create a responsive React project and practise component design."),
            new CareerProfile("data-analyst", "Data Analyst",
                    "Turn structured data into useful insights through querying, analysis and visualisation.",
                    Set.of("data", "analytics", "statistics", "business", "problem solving"),
                    Set.of("sql", "excel", "python", "pandas", "statistics", "power bi", "tableau", "data visualization"),
                    "Analyse a public dataset with SQL or Python and present a small dashboard."),
            new CareerProfile("ai-ml-engineer", "AI/ML Engineer",
                    "Develop machine-learning and AI-powered applications, from data preparation to evaluation.",
                    Set.of("artificial intelligence", "machine learning", "data", "research", "python"),
                    Set.of("python", "machine learning", "statistics", "pytorch", "tensorflow", "scikit-learn", "model evaluation"),
                    "Train and evaluate a small machine-learning model, then document its limitations."),
            new CareerProfile("qa-engineer", "QA Engineer",
                    "Improve software quality through test planning, functional testing and automation.",
                    Set.of("testing", "quality", "problem solving", "software", "automation"),
                    Set.of("manual testing", "test cases", "api testing", "postman", "sql", "selenium", "java"),
                    "Write test cases for an existing application and test its REST API.")
    );

    public CareerAnalysisResponse analyze(CareerAnalysisRequest request) {
        Set<String> interests = tokens(request.interests());
        Set<String> skills = tokens(request.currentSkills());
        String requestedRole = normalize(request.targetRole());

        List<CareerRecommendation> recommendations = CAREERS.stream()
                .map(profile -> toRecommendation(profile, interests, skills))
                .sorted(Comparator.comparingInt(CareerRecommendation::matchScore).reversed()
                        .thenComparing(CareerRecommendation::role))
                .collect(Collectors.toList());

        if (!requestedRole.isBlank()) {
            recommendations.sort((a, b) -> {
                boolean aTarget = normalize(a.role()).equals(requestedRole)
                        || a.careerKey().equals(requestedRole);
                boolean bTarget = normalize(b.role()).equals(requestedRole)
                        || b.careerKey().equals(requestedRole);
                return Boolean.compare(bTarget, aTarget);
            });
        }

        return new CareerAnalysisResponse(
                "Rule-based keyword matching",
                "Scores show keyword overlap with the supplied interests and skills. They are guidance only, not a measure of ability or hiring probability.",
                recommendations
        );
    }

    private CareerRecommendation toRecommendation(
            CareerProfile profile, Set<String> interests, Set<String> skills) {
        List<String> matchedInterests = profile.interests().stream()
                .filter(interests::contains).sorted().toList();
        List<String> matchedSkills = profile.skills().stream()
                .filter(skills::contains).sorted().toList();
        List<String> missingSkills = profile.skills().stream()
                .filter(skill -> !skills.contains(skill)).sorted().toList();

        int possible = profile.interests().size() * 2 + profile.skills().size() * 3;
        int earned = matchedInterests.size() * 2 + matchedSkills.size() * 3;
        int score = possible == 0 ? 0 : Math.round(earned * 100.0f / possible);

        return new CareerRecommendation(
                profile.key(), profile.role(), profile.description(), score,
                matchedInterests, matchedSkills, missingSkills, profile.nextStep()
        );
    }

    private Set<String> tokens(String value) {
        if (value == null || value.isBlank()) return Set.of();
        return Arrays.stream(value.toLowerCase(Locale.ROOT).split("[,;\\n\\r]+"))
                .map(String::trim)
                .filter(token -> !token.isBlank())
                .collect(Collectors.toSet());
    }

    private String normalize(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).trim();
    }
}
