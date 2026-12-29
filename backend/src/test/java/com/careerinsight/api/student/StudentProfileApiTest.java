package com.careerinsight.api.student;

import com.careerinsight.api.CareerInsightApiApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = CareerInsightApiApplication.class)
@AutoConfigureMockMvc
class StudentProfileApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void healthEndpointReturnsUp() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void studentCanRegisterAndBeRetrieved() throws Exception {
        String request = """
                {
                  "fullName": "Asha Kumar",
                  "email": "asha.api.test@example.com",
                  "degree": "B.Tech AI & Data Science",
                  "graduationYear": 2027,
                  "careerGoal": "Java Full Stack Developer",
                  "interests": "Backend development",
                  "currentSkills": "Java, SQL"
                }
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.email").value("asha.api.test@example.com"));

        mockMvc.perform(get("/api/students/lookup")
                        .param("email", "asha.api.test@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Asha Kumar"));
    }

    @Test
    void duplicateEmailIsRejected() throws Exception {
        String request = """
                {
                  "fullName": "Duplicate Student",
                  "email": "duplicate.api.test@example.com"
                }
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isConflict());
    }

    @Test
    void invalidEmailIsRejected() throws Exception {
        String request = """
                {
                  "fullName": "Invalid Student",
                  "email": "not-an-email"
                }
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());
    }
}