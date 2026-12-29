package com.careerinsight.api.resume;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Locale;

@RestController
@RequestMapping("/api/resumes")
public class ResumeAnalysisController {

    private final ResumeAnalysisService service;
    private final Tika tika = new Tika();

    public ResumeAnalysisController(ResumeAnalysisService service) {
        this.service = service;
    }

    @PostMapping(value = "/analyze", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResumeAnalysisResponse analyze(
            @RequestParam("file") MultipartFile file,
            @RequestParam("targetRole") String targetRole) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select a non-empty resume file.");
        }
        if (file.getSize() > 10 * 1024 * 1024) {
            throw new IllegalArgumentException("Resume must be 10 MB or smaller.");
        }

        String name = file.getOriginalFilename() == null ? "resume" : file.getOriginalFilename();
        String lowerName = name.toLowerCase(Locale.ROOT);
        if (!(lowerName.endsWith(".pdf") || lowerName.endsWith(".doc") || lowerName.endsWith(".docx"))) {
            throw new IllegalArgumentException("Supported formats are PDF, DOC, and DOCX.");
        }

        String extractedText;
        try {
            extractedText = tika.parseToString(file.getInputStream());
        } catch (TikaException e) {
            throw new IllegalArgumentException("The resume could not be parsed. Please upload a valid text-based PDF, DOC, or DOCX file.", e);
        }

        if (extractedText == null || extractedText.isBlank()) {
            throw new IllegalArgumentException("No readable text was found. If this is a scanned PDF, run OCR first or upload a text-based PDF/DOCX.");
        }
        return service.analyze(name, targetRole, extractedText);
    }
}
