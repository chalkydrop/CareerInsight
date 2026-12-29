package com.careerinsight.api.career;

import com.careerinsight.api.CareerInsightApiApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = CareerInsightApiApplication.class)
@AutoConfigureMockMvc
class CareerRecommendationApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void analysisReturnsRankedCareerRecommendationsAndSkillGaps() throws Exception {
        String request = """
                {
                  "interests": "backend, databases, web development",
                  "currentSkills": "java, sql, mysql",
                  "targetRole": "Java Full Stack Developer"
                }
                """;

        mockMvc.perform(post("/api/careers/analyze")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.method").value("Rule-based keyword matching"))
                .andExpect(jsonPath("$.recommendations[0].careerKey").value("java-full-stack"))
                .andExpect(jsonPath("$.recommendations[0].matchedSkills").isArray())
                .andExpect(jsonPath("$.recommendations[0].missingSkills").isArray())
                .andExpect(jsonPath("$.recommendations[0].matchScore").isNumber());
    }

    @Test
    void analysisAcceptsAnEmptyProfileWithoutFailing() throws Exception {
        mockMvc.perform(post("/api/careers/analyze")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.recommendations.length()").value(5))
                .andExpect(jsonPath("$.recommendations[0].matchScore").value(0));
    }
}
