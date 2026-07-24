package com.altaf.pagepulse.controller;

import com.altaf.pagepulse.dto.AnalyzeRequest;
import com.altaf.pagepulse.dto.AnalyzeResponse;
import com.altaf.pagepulse.service.AnalyzeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AnalyzeController {

    private final AnalyzeService analyzeService;

    public AnalyzeController(AnalyzeService analyzeService) {
        this.analyzeService = analyzeService;
    }

    @PostMapping("/analyze")
    public AnalyzeResponse analyze(@Valid @RequestBody AnalyzeRequest request) {
        return analyzeService.analyze(request.getUrl());
    }
}