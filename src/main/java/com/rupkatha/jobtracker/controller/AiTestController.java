package com.rupkatha.jobtracker.controller;

import com.rupkatha.jobtracker.dto.AiMatchResponse;
import com.rupkatha.jobtracker.service.LocalAiMatchingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
public class AiTestController {

    private final LocalAiMatchingService aiService;

    public AiTestController(LocalAiMatchingService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/test")
    public AiMatchResponse test() {

        int ruleScore = 72;
        List<String> missingSkills = List.of("Docker", "Kubernetes");

        return aiService.explainMatch(ruleScore, missingSkills);
    }
}
