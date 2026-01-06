package com.rupkatha.jobtracker.dto;

import java.util.List;

public class AiMatchResponse {

    private int semanticScore;
    private String explanation;
    private List<String> missingSkills;

    public int getSemanticScore() {
        return semanticScore;
    }

    public void setSemanticScore(int semanticScore) {
        this.semanticScore = semanticScore;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }
}
