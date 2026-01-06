package com.rupkatha.jobtracker.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rupkatha.jobtracker.dto.AiMatchResponse;
import com.rupkatha.jobtracker.dto.OllamaResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class LocalAiMatchingService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public LocalAiMatchingService(WebClient webClient) {
        this.webClient = webClient;
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Phi is used ONLY to explain the match.
     * Score and missing skills come from rule-based logic.
     */
    public AiMatchResponse explainMatch(int score, List<String> missingSkills) {

        String prompt = """
Task:
Explain a resume–job match result clearly and professionally.

Facts (DO NOT CHANGE THESE):
- Match score: %d
- Missing skills: %s

Rules:
- Do NOT invent skills
- Do NOT change the score
- Keep explanation under 3 sentences
- Be concise and professional

Return ONLY valid JSON:
{
  "explanation": "explanation text"
}
""".formatted(score, missingSkills);

        OllamaResponse ollamaResponse = webClient.post()
                .uri("/api/generate")
                .header("Content-Type", "application/json")
                .bodyValue(Map.of(
                        "model", "phi",
                        "prompt", prompt,
                        "stream", false
                ))
                .retrieve()
                .bodyToMono(OllamaResponse.class)
                .block();

        AiMatchResponse response = new AiMatchResponse();
        response.setSemanticScore(score);
        response.setMissingSkills(missingSkills);

        if (ollamaResponse == null || ollamaResponse.getResponse() == null) {
            response.setExplanation(defaultExplanation(missingSkills));
            return response;
        }

        try {
            String json = extractJson(ollamaResponse.getResponse());

            Map<String, Object> parsed =
                    objectMapper.readValue(json, Map.class);

            Object explanationObj = parsed.get("explanation");

            if (explanationObj != null) {
                response.setExplanation(explanationObj.toString());
            } else {
                response.setExplanation(defaultExplanation(missingSkills));
            }

            return response;

        } catch (Exception e) {
            response.setExplanation(defaultExplanation(missingSkills));
            return response;
        }
    }

    // ---------- helpers ----------

    private String extractJson(String text) {
        int start = text.indexOf('{');
        int end = text.lastIndexOf('}');
        if (start == -1 || end == -1 || start >= end) {
            throw new RuntimeException("No JSON found in AI response");
        }
        return text.substring(start, end + 1);
    }

    private String defaultExplanation(List<String> missingSkills) {
        if (missingSkills == null || missingSkills.isEmpty()) {
            return "The resume matches most of the job requirements and demonstrates relevant technical skills.";
        }
        return "The resume meets several key requirements but is missing skills such as "
                + String.join(", ", missingSkills)
                + ", which are important for this role.";
    }
}
