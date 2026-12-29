package com.careerinsight.api.student;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentProfileController {

    private final StudentProfileService service;

    public StudentProfileController(StudentProfileService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentProfileResponse create(@Valid @RequestBody StudentProfileRequest request) {
        return service.create(request);
    }

    @GetMapping
    public java.util.List<StudentProfileResponse> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public StudentProfileResponse update(
            @PathVariable Long id,
            @Valid @RequestBody StudentProfileRequest request
    ) {
        return service.update(id, request);
    }

    @GetMapping("/{id}")
    public StudentProfileResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/lookup")
    public StudentProfileResponse getByEmail(@RequestParam String email) {
        return service.getByEmail(email);
    }
}