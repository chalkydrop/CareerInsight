package com.careerinsight.api.student;

import java.time.LocalDateTime;

public record StudentProfileResponse(
        Long id,
        String fullName,
        String email,
        String degree,
        Integer graduationYear,
        String careerGoal,
        String interests,
        String currentSkills,
        LocalDateTime createdAt
) {
    public static StudentProfileResponse from(StudentProfile profile) {
        return new StudentProfileResponse(
                profile.getId(),
                profile.getFullName(),
                profile.getEmail(),
                profile.getDegree(),
                profile.getGraduationYear(),
                profile.getCareerGoal(),
                profile.getInterests(),
                profile.getCurrentSkills(),
                profile.getCreatedAt()
        );
    }
}