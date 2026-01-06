package com.rupkatha.jobtracker.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "match_results")
public class MatchResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long resumeId;
    private Long jdId;

    private double score;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String missingKeywords;

    private LocalDateTime createdAt;

    public MatchResult() {}

    public MatchResult(Long resumeId, Long jdId, double score, String missingKeywords) {
        this.resumeId = resumeId;
        this.jdId = jdId;
        this.score = score;
        this.missingKeywords = missingKeywords;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getResumeId() { return resumeId; }
    public Long getJdId() { return jdId; }
    public double getScore() { return score; }
    public String getMissingKeywords() { return missingKeywords; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
