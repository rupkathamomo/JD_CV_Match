package com.rupkatha.jobtracker.controller;

import com.rupkatha.jobtracker.entity.JobDescription;
import com.rupkatha.jobtracker.service.JobDescriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jds")
public class JobDescriptionController {

    private final JobDescriptionService service;

    public JobDescriptionController(JobDescriptionService service) {
        this.service = service;
    }
    @GetMapping
    public List<JobDescription> getAll() {
        return service.getAll();
    }
    @PostMapping
    public JobDescription create(@RequestParam String title,
                                 @RequestBody String content) {
        return service.save(title, content);
    }
}
