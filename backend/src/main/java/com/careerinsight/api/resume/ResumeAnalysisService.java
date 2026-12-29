package com.careerinsight.api.resume;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Pattern;

@Service
public class ResumeAnalysisService {

    private static final Map<String, List<String>> ROLE_SKILLS = Map.of(
            "backend", List.of("Java", "OOP", "Spring Boot", "REST API", "SQL", "MySQL", "Git", "JUnit", "Spring Security", "Hibernate", "Postman"),
            "data", List.of("Python", "SQL", "Excel", "Pandas", "NumPy", "Statistics", "Power BI", "Tableau", "Data Visualization"),
            "frontend", List.of("HTML", "CSS", "JavaScript", "React", "TypeScript", "Responsive Design", "Accessibility", "Git"),
            "cloud", List.of("Linux", "Networking", "AWS", "Docker", "CI/CD", "Git", "SQL", "Monitoring")
    );

    private static final Map<String, List<String>> ALIASES = Map.ofEntries(
            Map.entry("Java", List.of("java")),
            Map.entry("OOP", List.of("object oriented", "object-oriented", "oops")),
            Map.entry("Spring Boot", List.of("spring boot")),
            Map.entry("REST API", List.of("rest api", "restful api", "rest services")),
            Map.entry("SQL", List.of("sql", "structured query language")),
            Map.entry("MySQL", List.of("mysql")),
            Map.entry("Git", List.of("git", "github")),
            Map.entry("JUnit", List.of("junit")),
            Map.entry("Spring Security", List.of("spring security", "jwt")),
            Map.entry("Hibernate", List.of("hibernate", "jpa")),
            Map.entry("Postman", List.of("postman")),
            Map.entry("Python", List.of("python")),
            Map.entry("Excel", List.of("excel", "spreadsheet")),
            Map.entry("Pandas", List.of("pandas")),
            Map.entry("NumPy", List.of("numpy")),
            Map.entry("Statistics", List.of("statistics", "statistical")),
            Map.entry("Power BI", List.of("power bi")),
            Map.entry("Tableau", List.of("tableau")),
            Map.entry("Data Visualization", List.of("data visualization", "data visualisation")),
            Map.entry("HTML", List.of("html")),
            Map.entry("CSS", List.of("css")),
            Map.entry("JavaScript", List.of("javascript", "java script")),
            Map.entry("React", List.of("react", "react.js", "reactjs")),
            Map.entry("TypeScript", List.of("typescript")),
            Map.entry("Responsive Design", List.of("responsive design", "responsive")),
            Map.entry("Accessibility", List.of("accessibility", "wcag")),
            Map.entry("Linux", List.of("linux")),
            Map.entry("Networking", List.of("networking", "tcp/ip", "dns")),
            Map.entry("AWS", List.of("aws", "amazon web services")),
            Map.entry("Docker", List.of("docker", "containerization", "containerisation")),
            Map.entry("CI/CD", List.of("ci/cd", "continuous integration", "continuous deployment")),
            Map.entry("Monitoring", List.of("monitoring", "prometheus", "grafana"))
    );

    public ResumeAnalysisResponse analyze(String fileName, String role, String text) {
        String key = role == null ? "" : role.toLowerCase(Locale.ROOT).trim();
        List<String> required = ROLE_SKILLS.get(key);
        if (required == null) {
            throw new IllegalArgumentException("Unsupported target role. Choose backend, data, frontend, or cloud.");
        }

        String normalizedText = " " + text.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9+#./ -]", " ") + " ";
        List<String> extracted = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : ALIASES.entrySet()) {
            if (entry.getValue().stream().anyMatch(alias -> containsTerm(normalizedText, alias))) {
                extracted.add(entry.getKey());
            }
        }
        Collections.sort(extracted);

        List<String> matched = required.stream().filter(extracted::contains).toList();
        List<String> missing = required.stream().filter(skill -> !extracted.contains(skill)).toList();
        int score = Math.round(matched.size() * 100.0f / required.size());

        String roleName = switch (key) {
            case "backend" -> "Java Backend Developer";
            case "data" -> "Data Analyst";
            case "frontend" -> "Frontend Developer";
            case "cloud" -> "Cloud Support Engineer";
            default -> key;
        };

        return new ResumeAnalysisResponse(
                fileName, roleName, "Apache Tika text extraction + rule-based skill matching",
                score, extracted, matched, missing,
                "This score measures detected keyword coverage only. It does not measure skill proficiency, resume quality, or hiring probability. Review the extracted skills for accuracy."
        );
    }

    private boolean containsTerm(String text, String term) {
        String escaped = Pattern.quote(term.toLowerCase(Locale.ROOT));
        return Pattern.compile("(?<![a-z0-9])" + escaped + "(?![a-z0-9])").matcher(text).find();
    }
}
