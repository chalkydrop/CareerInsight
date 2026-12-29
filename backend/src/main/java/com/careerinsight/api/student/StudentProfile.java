package com.careerinsight.api.student;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "student_profiles", uniqueConstraints = {
        @UniqueConstraint(name = "uk_student_profiles_email", columnNames = "email")
})
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 150)
    private String email;

    @Column(length = 120)
    private String degree;

    private Integer graduationYear;

    @Column(length = 120)
    private String careerGoal;

    @Column(columnDefinition = "TEXT")
    private String interests;

    @Column(columnDefinition = "TEXT")
    private String currentSkills;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected StudentProfile() {
    }

    public StudentProfile(String fullName, String email, String degree,
                          Integer graduationYear, String careerGoal,
                          String interests, String currentSkills) {
        this.fullName = fullName;
        this.email = email;
        this.degree = degree;
        this.graduationYear = graduationYear;
        this.careerGoal = careerGoal;
        this.interests = interests;
        this.currentSkills = currentSkills;
    }

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getDegree() { return degree; }
    public Integer getGraduationYear() { return graduationYear; }
    public String getCareerGoal() { return careerGoal; }
    public String getInterests() { return interests; }
    public String getCurrentSkills() { return currentSkills; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void update(String fullName, String degree, Integer graduationYear,
                       String careerGoal, String interests, String currentSkills) {
        this.fullName = fullName;
        this.degree = degree;
        this.graduationYear = graduationYear;
        this.careerGoal = careerGoal;
        this.interests = interests;
        this.currentSkills = currentSkills;
    }
}