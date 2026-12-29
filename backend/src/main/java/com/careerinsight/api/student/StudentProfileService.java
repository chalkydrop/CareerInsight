package com.careerinsight.api.student;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentProfileService {

    private final StudentProfileRepository repository;

    public StudentProfileService(StudentProfileRepository repository) {
        this.repository = repository;
    }

    public StudentProfileResponse create(StudentProfileRequest request) {
        if (repository.existsByEmailIgnoreCase(request.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A student profile with this email already exists."
            );
        }

        StudentProfile profile = new StudentProfile(
                request.fullName().trim(),
                request.email().trim().toLowerCase(),
                request.degree(),
                request.graduationYear(),
                request.careerGoal(),
                request.interests(),
                request.currentSkills()
        );

        return StudentProfileResponse.from(repository.save(profile));
    }


    public List<StudentProfileResponse> getAll() {
        return repository.findAll().stream()
                .map(StudentProfileResponse::from)
                .toList();
    }

    public StudentProfileResponse update(Long id, StudentProfileRequest request) {
        StudentProfile profile = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student profile not found."
                ));

        profile.update(
                request.fullName().trim(),
                request.degree(),
                request.graduationYear(),
                request.careerGoal(),
                request.interests(),
                request.currentSkills()
        );

        return StudentProfileResponse.from(repository.save(profile));
    }

    public StudentProfileResponse getById(Long id) {
        StudentProfile profile = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student profile not found."
                ));
        return StudentProfileResponse.from(profile);
    }

    public StudentProfileResponse getByEmail(String email) {
        StudentProfile profile = repository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student profile not found."
                ));
        return StudentProfileResponse.from(profile);
    }
}