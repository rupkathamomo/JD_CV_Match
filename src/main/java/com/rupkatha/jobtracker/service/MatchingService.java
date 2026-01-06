package com.rupkatha.jobtracker.service;

import com.rupkatha.jobtracker.dto.AiMatchResponse;
import com.rupkatha.jobtracker.entity.*;
import com.rupkatha.jobtracker.repository.*;
import com.rupkatha.jobtracker.util.KeywordMatcher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MatchingService {

    private final ResumeRepository resumeRepo;
    private final JobDescriptionRepository jdRepo;
    private final MatchResultRepository matchRepo;
    private final LocalAiMatchingService aiService;   // ✅ NEW

    public MatchingService(
            ResumeRepository resumeRepo,
            JobDescriptionRepository jdRepo,
            MatchResultRepository matchRepo,
            LocalAiMatchingService aiService           // ✅ NEW
    ) {
        this.resumeRepo = resumeRepo;
        this.jdRepo = jdRepo;
        this.matchRepo = matchRepo;
        this.aiService = aiService;
    }

    public AiMatchResponse match(Long resumeId, Long jdId) {

        Resume resume = resumeRepo.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        JobDescription jd = jdRepo.findById(jdId)
                .orElseThrow(() -> new RuntimeException("JD not found"));

        // 🔹 RULE-BASED MATCHING (unchanged)
        Map<String, Object> result =
                KeywordMatcher.match(resume.getContent(), jd.getContent());

        double score = ((Number) result.get("score")).doubleValue();

        @SuppressWarnings("unchecked")
        Set<String> missingSet = (Set<String>) result.get("missing");

        List<String> missingSkills = List.copyOf(missingSet);

        String missingKeywords =
                String.join(", ", missingSkills);

        // 🔹 SAVE MATCH RESULT (DB)
        MatchResult matchResult =
                new MatchResult(resumeId, jdId, score, missingKeywords);

        matchRepo.save(matchResult);

        // 🔹 AI EXPLANATION (NEW)
        return aiService.explainMatch((int) score, missingSkills);
    }
}
