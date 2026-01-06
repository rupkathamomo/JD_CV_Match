package com.rupkatha.jobtracker.controller;

import com.rupkatha.jobtracker.entity.Resume;
import com.rupkatha.jobtracker.service.ResumeService;
import com.rupkatha.jobtracker.util.ResumeTextExtractor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    private final ResumeService service;

    public ResumeController(ResumeService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public Resume uploadResume(@RequestParam("file") MultipartFile file) {

        String filename = file.getOriginalFilename();
        String fileType = filename.substring(filename.lastIndexOf('.') + 1);

        String content = ResumeTextExtractor.extractText(file);

        return service.saveUploadedResume(filename, fileType, content);
    }

    @GetMapping
    public List<Resume> getAll() {
        return service.getAll();
    }
}
