package com.rupkatha.jobtracker.controller;

import com.rupkatha.jobtracker.dto.AiMatchResponse;
import com.rupkatha.jobtracker.service.MatchingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/match")
public class MatchingController {

    private final MatchingService service;

    public MatchingController(MatchingService service) {
        this.service = service;
    }

    @PostMapping
    public AiMatchResponse match(
            @RequestParam Long resumeId,
            @RequestParam Long jdId
    ) {
        return service.match(resumeId, jdId);
    }
}
