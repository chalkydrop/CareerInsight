package com.careerinsight.api.career;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/careers")
public class CareerRecommendationController {

    private final CareerRecommendationService service;

    public CareerRecommendationController(CareerRecommendationService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public CareerAnalysisResponse analyze(@Valid @RequestBody CareerAnalysisRequest request) {
        return service.analyze(request);
    }
}
